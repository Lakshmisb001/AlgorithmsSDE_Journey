//package OPERATORS;

public  class cinema{
    public static void main(String[] args){
      
         int Audience = 125;
         int SeatsPerRow = 12;
         int CompletedRows = Audience/SeatsPerRow;
         int remainaingseat = Audience%SeatsPerRow;
         int peopleInLastRow = remainaingseat;
        System.out.println("Completed Rows:"+CompletedRows);
        System.out.println("People in Last Row:"+peopleInLastRow);

 
}
}