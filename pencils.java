void main()
{
  
    IO.print("Enter your box:");
    int box = Integer.parseInt(IO.readln());
    IO.print("Enter your pencils:");
    int pencils = Integer.parseInt(IO.readln());

    int total = box * pencils;

    IO.println("Total number of pencils = " + total + " pieces");
}
