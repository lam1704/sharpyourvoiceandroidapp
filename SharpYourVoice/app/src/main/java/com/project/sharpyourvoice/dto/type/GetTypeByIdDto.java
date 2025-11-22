package com.project.sharpyourvoice.dto.type;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class GetTypeByIdDto {

    // The API will likely return an object of type GTBIResponse
    public static class GTBIResponse {

        @SerializedName("typeID")
        private int typeID;

        @SerializedName("name")
        private String name;

        @SerializedName("practices")
        private List<GTBIPractice> practices;

        // --- Getters and Setters ---

        public int getTypeID() {
            return typeID;
        }

        public void setTypeID(int typeID) {
            this.typeID = typeID;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public List<GTBIPractice> getPractices() {
            return practices;
        }

        public void setPractices(List<GTBIPractice> practices) {
            this.practices = practices;
        }
    }

    public static class GTBIPractice {

        @SerializedName("practiceID")
        private int practiceID;

        @SerializedName("title")
        private String title;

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
    }
}
