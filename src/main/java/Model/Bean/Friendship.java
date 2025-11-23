package Model.Bean;

import java.sql.Timestamp;
import java.util.UUID;

public class Friendship {
	long id;
	UUID userID;
	UUID friendID;
	String status;
	UUID requestBy;
	Timestamp responseAt;
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public UUID getUserID() {
		return userID;
	}
	public void setUserID(UUID userID) {
		this.userID = userID;
	}
	public UUID getFriendID() {
		return friendID;
	}
	public void setFriendID(UUID friendID) {
		this.friendID = friendID;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public UUID getRequestBy() {
		return requestBy;
	}
	public void setRequestBy(UUID requestBy) {
		this.requestBy = requestBy;
	}
	public Timestamp getResponseAt() {
		return responseAt;
	}
	public void setResponseAt(Timestamp responseAt) {
		this.responseAt = responseAt;
	}
	
}
