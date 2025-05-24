package ambient_intelligence.logic;

import ambient_intelligence.users.boundaries.UserBoundary;

import java.util.List;

public interface UserServiceWithUserValidation extends UserServiceWithPagination {
	
	void deleteAllUsers(String userSystemID, String userEmail);
	List<UserBoundary> getAllUsers(int size, int page,String userSystemID, String userEmail);
}
