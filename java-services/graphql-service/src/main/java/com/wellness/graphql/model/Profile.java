package com.wellness.graphql.model;
public class Profile {
  public String userId; public String gender; public String pronouns;
  public Integer heightCm; public Double weightKg; public String activityLevel;
  public String getUserId(){return userId;} public void setUserId(String v){userId=v;}
  public String getGender(){return gender;} public void setGender(String v){gender=v;}
  public String getPronouns(){return pronouns;} public void setPronouns(String v){pronouns=v;}
  public Integer getHeightCm(){return heightCm;} public void setHeightCm(Integer v){heightCm=v;}
  public Double getWeightKg(){return weightKg;} public void setWeightKg(Double v){weightKg=v;}
  public String getActivityLevel(){return activityLevel;} public void setActivityLevel(String v){activityLevel=v;}
}
