public class s {
    public static void main(String arg[]) {
        //     String day = "monday";
        //     String result = "";
        //     switch (day) {
        //         case "Monday" -> result = "6am";
        //         case "saturday", "sunday" -> result = "7am";
        //         default -> result = "8am";

        //     }
        //     System.out.println(result);

        // }   
                   // this is the second way of this code 
        String day = "monday";
        String result = "";
        result=switch (day) {
            case "monday" ->  "6am";
            case "saturday", "sunday" ->   "7am";
            // we can also used yield in case we dont want to use -> this 
            default -> "8am";

        };
        System.out.println(result);

    }
    
}
