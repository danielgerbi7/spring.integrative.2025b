package ambient_intelligence.logic;

import java.util.List;

import ambient_intelligence.commands.boundaries.CommandBoundary;
import ambient_intelligence.users.boundaries.UserBoundary;

public interface UserServiceWithSearch extends UserServiceWithPagination {
	
	void deleteAllUsers(String userSystemID, String userEmail);
	List<UserBoundary> getNonAdminUsers(int page, int size);
	List<UserBoundary> getAllUsers(int size, int page,String userSystemID, String userEmail);
}
