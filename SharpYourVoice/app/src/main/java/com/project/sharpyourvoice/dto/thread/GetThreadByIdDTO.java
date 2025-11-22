package com.project.sharpyourvoice.dto.thread;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class GetThreadByIdDTO {

    @SerializedName("threadID")
    private int threadID;

    @SerializedName("userID")
    private String userID; // Guid

    @SerializedName("title")
    private String title;

    @SerializedName("content")
    private String content;

    @SerializedName("isPinned")
    private boolean isPinned;

    @SerializedName("createdDate")
    private String createdDate;

    @SerializedName("user")
    private UserInThread user;

    @SerializedName("votes")
    private List<VoteInThread> votes;

    public int getThreadID() {
        return threadID;
    }

    public void setThreadID(int threadID) {
        this.threadID = threadID;
    }

    public String getUserID() {
        return userID;
    }

    public void setUserID(String userID) {
        this.userID = userID;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public boolean isPinned() {
        return isPinned;
    }

    public void setPinned(boolean pinned) {
        isPinned = pinned;
    }

    public String getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(String createdDate) {
        this.createdDate = createdDate;
    }

    public UserInThread getUser() {
        return user;
    }

    public void setUser(UserInThread user) {
        this.user = user;
    }

    public List<VoteInThread> getVotes() {
        return votes;
    }

    public void setVotes(List<VoteInThread> votes) {
        this.votes = votes;
    }

    public static class UserInThread {
        @SerializedName("id")
        private String id;

        @SerializedName("name")
        private String name;

        @SerializedName("email")
        private String email;

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getEmail() {
            return email;
        }

        public void setEmail(String email) {
            this.email = email;
        }
    }

    public static class VoteInThread {
        @SerializedName("userID")
        private String userID;

        @SerializedName("voteValue")
        private int voteValue;

        public String getUserID() {
            return userID;
        }

        public void setUserID(String userID) {
            this.userID = userID;
        }

        public int getVoteValue() {
            return voteValue;
        }

        public void setVoteValue(int voteValue) {
            this.voteValue = voteValue;
        }
    }
}
