package org.example;

import java.time.chrono.MinguoDate;

public class Ticket {
    private int id;
    private String createdAt;
    private int priority;
    public int getId() {
        return id;
    }
    public String getCreatedAt() {
        return createdAt;
    }
    public int getPriority() {
        return priority;
    }
    public String buildTicketId(String base){
       class IdBuilder{
           String build(){
               return base + "_some_clever_Id_building";
           }
       }
       return new IdBuilder().build();
   }
   public Runnable runOnce(){
       return new Runnable(){
           @Override
           public void run(){
               System.out.println("smth");
           }
       };
   }
    public String effectivelyfinal(String base){
       String id = base;
        class IdBuilder{
            String build(){
                return base + "_some_clever_Id_building";
            }
        }
        //base = "new value"; //--gives s compile-time error cause base is effectively final
        return new IdBuilder().build();
    }

}
