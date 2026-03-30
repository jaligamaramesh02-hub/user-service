package user.example.user.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.anyString;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import user.exception.CustomException;
import user.exception.ErrorMessage;
import user.model.User;
import user.repository.UserRepository;
import user.service.UserService;

@ExtendWith(MockitoExtension.class)
public class userServiceTest  {

	@Mock
	private UserRepository userRepository;

	@InjectMocks
	private UserService userService;

	@Test
	public void createUser()
	{
		List<User> userList= List.of(			
				new User(1,"kanvi","kanvi@123.com","123"));

		Mockito.when(userRepository.existsByUserEmail(anyString())).thenReturn(false);
		userService.createUser(userList);
		Mockito.verify(userRepository).saveAll(userList);
	}

	@Test
	public void duplicateEmail()
	{
		List<User> userList= List.of(			
				new User(1,"kanvi","kanvi@123.com","123"),
				new User(2,"shanvi", "kanvi@123.com","424"));

		Mockito.when(userRepository.existsByUserEmail(anyString())).thenReturn(false);
		CustomException ex= assertThrows(CustomException.class, ()->
		{
			userService.createUser(userList);
		});

		assertTrue(ex.getMessage().contains("duplicate email in request: "));
	}

	@Test
	public void testEmailAlreadyExisted()
	{
		List<User> userList= List.of(			
				new User(1,"kanvi","kanvi@123.com","123"),
				new User(2,"anvik", "anvik@123.com","424"));
		Mockito.when(userRepository.existsByUserEmail("kanvi@123.com")).thenReturn(false);
		Mockito.when(userRepository.existsByUserEmail("anvik@123.com")).thenReturn(true);

		CustomException ex= assertThrows(CustomException.class, ()->
		{
			userService.createUser(userList);
		});
		assertEquals(ErrorMessage.USER_CREATE_FAILED.getMessage(), ex.getMessage());

	}
}