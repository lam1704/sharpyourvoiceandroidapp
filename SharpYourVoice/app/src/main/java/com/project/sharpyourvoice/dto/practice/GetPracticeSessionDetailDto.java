package com.project.sharpyourvoice.dto.practice;

import com.google.gson.annotations.SerializedName;

public class GetPracticeSessionDetailDto {

    public static class GPSDResponse {
        @SerializedName("sessionID")
        private int sessionID;
        @SerializedName("userID")
        private String userID;
        @SerializedName("practiceID")
        private int practiceID;
        @SerializedName("startedAt")
        private String startedAt;
        @SerializedName("endedAt")
        private String endedAt;
        @SerializedName("totalDuration")
        private int totalDuration;
        @SerializedName("practiceRecording")
        private GPSDPracticeRecording practiceRecording;
        @SerializedName("practice")
        private GPSDPractice practice;
        @SerializedName("user")
        private GPSDUser user;

        public int getSessionID() {
            return sessionID;
        }

        public void setSessionID(int sessionID) {
            this.sessionID = sessionID;
        }

        public String getUserID() {
            return userID;
        }

        public void setUserID(String userID) {
            this.userID = userID;
        }

        public int getPracticeID() {
            return practiceID;
        }

        public void setPracticeID(int practiceID) {
            this.practiceID = practiceID;
        }

        public String getStartedAt() {
            return startedAt;
        }

        public void setStartedAt(String startedAt) {
            this.startedAt = startedAt;
        }

        public String getEndedAt() {
            return endedAt;
        }

        public void setEndedAt(String endedAt) {
            this.endedAt = endedAt;
        }

        public int getTotalDuration() {
            return totalDuration;
        }

        public void setTotalDuration(int totalDuration) {
            this.totalDuration = totalDuration;
        }

        public GPSDPracticeRecording getPracticeRecording() {
            return practiceRecording;
        }

        public void setPracticeRecording(GPSDPracticeRecording practiceRecording) {
            this.practiceRecording = practiceRecording;
        }

        public GPSDPractice getPractice() {
            return practice;
        }

        public void setPractice(GPSDPractice practice) {
            this.practice = practice;
        }

        public GPSDUser getUser() {
            return user;
        }

        public void setUser(GPSDUser user) {
            this.user = user;
        }
    }

    public static class GPSDPracticeRecording {
        @SerializedName("duration")
        private int duration;
        @SerializedName("notes")
        private String notes;
        @SerializedName("audioRecordingURL")
        private String audioRecordingURL;
        @SerializedName("score")
        private Double score;
        @SerializedName("detailScoreURL")
        private String detailScoreURL;

        public int getDuration() {
            return duration;
        }

        public void setDuration(int duration) {
            this.duration = duration;
        }

        public String getNotes() {
            return notes;
        }

        public void setNotes(String notes) {
            this.notes = notes;
        }

        public String getAudioRecordingURL() {
            return audioRecordingURL;
        }

        public void setAudioRecordingURL(String audioRecordingURL) {
            this.audioRecordingURL = audioRecordingURL;
        }

        public Double getScore() {
            return score;
        }

        public void setScore(Double score) {
            this.score = score;
        }

        public String getDetailScoreURL() {
            return detailScoreURL;
        }

        public void setDetailScoreURL(String detailScoreURL) {
            this.detailScoreURL = detailScoreURL;
        }
    }

    public static class GPSDPractice {
        @SerializedName("practiceID")
        private int practiceID;
        @SerializedName("title")
        private String title;
        @SerializedName("description")
        private String description;
        @SerializedName("practiceScriptURL")
        private String practiceScriptURL;

        public int getPracticeID() {
            return practiceID;
        }

        public void setPracticeID(int practiceID) {
            this.practiceID = practiceID;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public String getDescription() {
            return description;
        }

        public void setDescription(String description) {
            this.description = description;
        }

        public String getPracticeScriptURL() {
            return practiceScriptURL;
        }

        public void setPracticeScriptURL(String practiceScriptURL) {
            this.practiceScriptURL = practiceScriptURL;
        }
    }

    public static class GPSDUser {
        @SerializedName("name")
        private String name;
        @SerializedName("email")
        private String email;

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
}
