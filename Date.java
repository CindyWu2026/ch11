public class Date
{
   private int year;
   private int month;
   private int date;
   public Date()
   {
       year=2008;
       month=06;
       date=30;
   }
   public Date(int year,int month,int date)
   {
       this.year=year;
       this.month=month;
       this.date=date;
   }
   public static void main(String[] args)
   {
       Date birthday=new Date();
   }
}