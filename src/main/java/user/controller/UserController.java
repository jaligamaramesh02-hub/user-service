package user.controller;

import java.util.List;


import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


import user.model.User;
import user.model.UserDto;
import user.service.UserService;

@RestController
@RequestMapping("/user")
public class UserController {

	private final UserService userService;

	public UserController( UserService userService)
	{
		this.userService= userService;
	}

	@PostMapping("/create")
	public ResponseEntity<String> createUser(@RequestBody List<User> users)

	{
		userService.createUser(users);
		return ResponseEntity.ok("Successfully created");

	}
	@GetMapping("/get/{id}")
	public ResponseEntity<UserDto> getUser(@PathVariable Integer id)
	{
		UserDto userDto=userService.getUser(id);
		return ResponseEntity.ok(userDto);
	}
	@GetMapping("/get")
	public ResponseEntity<List<UserDto>> getAll(@RequestParam Integer id1,  @RequestParam Integer id2)
	{
		List<UserDto> userDto=userService.getAll(id1,id2);
		return ResponseEntity.ok(userDto);
	}
	@PutMapping("/update")
	public ResponseEntity<String> getUpdate(@RequestBody List<User> user)
	{
		userService.updateUser(user);
		return ResponseEntity.ok("updates successfully");
	}
	@DeleteMapping("/delete/{ids}")
	public ResponseEntity<String> deleteUser(@PathVariable List<Integer> ids)
	{
		userService.deleteUser(ids);
		return ResponseEntity.ok("successfully deleted");

	}
	@DeleteMapping("/soft/{ids}")
	public ResponseEntity<Boolean> softDelete(@PathVariable List<Integer> ids)
	{
		boolean status=userService.softDelete(ids);
		return ResponseEntity.ok(status);
	}

}
