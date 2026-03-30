package user.service;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import user.exception.CustomException;
import user.exception.ErrorMessage;
import user.model.User;
import user.model.UserDto;
import user.repository.UserRepository;


@Transactional
@Service
public class UserService {
	private final UserRepository userRepository;

	public UserService( UserRepository userRepository)
	{
		this.userRepository=userRepository;
	}


	public void createUser(List<User> users) {
		Set<String> email=new HashSet<>(); 
		for(User user:users)
		{
			if(!email.add(user.getUserEmail()))
			{
				throw new CustomException("duplicate email in request: "+user.getUserEmail());
			}
			if(userRepository.existsByUserEmail(user.getUserEmail()))
			{
				throw new CustomException(ErrorMessage.USER_CREATE_FAILED.getMessage());

			}
		}
		userRepository.saveAll(users);
	}

	@Transactional(readOnly = true)
	public UserDto getUser(Integer id) {
		User user=userRepository.findById(id).orElseThrow(()->new CustomException(ErrorMessage.USER_NOT_FOUND.getMessage()));
		return new UserDto(user.getUserId(), user.getUserName(), user.getUserEmail());
	}

	@Transactional(readOnly = true)
	public List<UserDto> getAll(Integer id1, Integer id2) {
		List<User> users=userRepository.findByUserIdBetween(id1, id2);

		Set<Integer> existingId=users.stream().map(User::getUserId).collect(Collectors.toSet());
		List<Integer> missingId=new ArrayList<>();
		for(int i=id1; i<=id2; i++)
		{
			if(!existingId.contains(i))
			{
				missingId.add(i);
			}
		}
		if(!missingId.isEmpty())
		{
			throw new CustomException(ErrorMessage.USER_NOT_FOUND.getMessage()+"- "+missingId);

		}
		return users.stream()
				.map(user->new UserDto(user.getUserId(), user.getUserName(),user.getUserEmail())).toList();
	}


	public void updateUser(List<User> usersToUpdate) {

		List<Integer> ids=usersToUpdate.stream().map(User::getUserId).collect(Collectors.toList());

		List<User> existingUsers=userRepository.findAllById(ids);

		Map<Integer,User> map=existingUsers.stream().collect(Collectors.toMap(User::getUserId, user->user));

		for(User user:usersToUpdate)
		{
			User existingUser=map.get(user.getUserId());
			if(existingUser==null)
			{
				throw new CustomException(ErrorMessage.USER_UPDATE_FAILED.getMessage()+"-"+user.getUserId());
			}
			existingUser.setUserName(user.getUserName());
			existingUser.setUserEmail(user.getUserEmail());
		}
		userRepository.saveAll(existingUsers);
	}
	public void deleteUser(List<Integer> ids) {
		List<User> users=userRepository.findAllById(ids);
		Set<Integer> existingIds=users.stream().map(User::getUserId).collect(Collectors.toSet());
		List<Integer> missingIds=ids.stream().filter(id->!existingIds.contains(id)).collect(Collectors.toList());
		if(!missingIds.isEmpty())
		{
			throw new CustomException(ErrorMessage.USER_DELETE_FAILED.getMessage()+" "+missingIds);
		}
		userRepository.deleteAllById(ids);
	}

	public boolean softDelete(List<Integer> ids) {
		List<User> users=userRepository.findAllById(ids);
		Set<Integer> existingIds=users.stream().map(User::getUserId).collect(Collectors.toSet());
		List<Integer> missingIds=ids.stream().filter(id->!existingIds.contains(id)).collect(Collectors.toList());
		if(!missingIds.isEmpty())
		{
			throw new CustomException(ErrorMessage.USER_DELETE_FAILED+" -"+missingIds);
		}
		users.forEach(user->user.setDeleted(true));
		userRepository.saveAll(users);
		return true;

	}



}