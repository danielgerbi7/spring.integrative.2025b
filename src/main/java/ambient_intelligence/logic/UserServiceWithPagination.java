package ambient_intelligence.logic;

import ambient_intelligence.users.boundaries.UserBoundary;

import java.util.List;

public interface UserServiceWithPagination extends UserService {
    List<UserBoundary> getAllUsers(int size, int page);
   
}
