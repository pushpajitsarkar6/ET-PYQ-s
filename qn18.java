interface RoomService {
    void requestService();
}

class Hotel {
    public StandardRoom getRoomService1() {
        return new StandardRoom();
    }
    public DeluxeRoom getRoomService2() {
        return new DeluxeRoom();
    }

    private class StandardRoom implements RoomService {
        public void requestService() {
            System.out.println("Room service is available for additional charge");
        }
    }
    private class DeluxeRoom extends StandardRoom {
        public void requestService() {
            System.out.println("Room service is included");
        }
    }
}

public class qn18 {
    public static void main(String[] args) {
        Hotel h = new Hotel();
        // CODE BLOCK

        // StandardRoom obj1 = new StandardRoom();   //OPTION - 1
        // DeluxeRoom obj2 = new DeluxeRoom();

        /*
            ❌ StandardRoom obj1 = new StandardRoom();
            ❌ DeluxeRoom obj2 = new DeluxeRoom();
    T       his fails because StandardRoom and DeluxeRoom are private.
        */

        RoomService obj1 = h.getRoomService1();   //OPTION - 2
        RoomService obj2 = h.getRoomService2();   //If StandardRoom implements RoomService → DeluxeRoom also implements RoomService.
        /*
        ✔ CORRECT

            Why?

            1️⃣ You are not accessing private classes directly
                You’re calling public methods of Hotel.

            2️⃣ Both returned objects are valid:

                getRoomService1() → returns a StandardRoom object

                getRoomService2() → returns a DeluxeRoom object

                Both objects implement the RoomService interface,
                so storing them in RoomService obj1, obj2 is perfectly valid.
        */

        // StandardRoom obj1 = h.getRoomService1();   //OPTION - 3
        // DeluxeRoom obj2 = h.getRoomService2();

        // RoomService obj1 = new StandardRoom();   //OPTION - 4
        // RoomService obj2 = new DeluxeRoom();
        /*
        Because you cannot write:

            new StandardRoom()

            new DeluxeRoom()

            Since they are private inside Hotel.
            Also a compile-time error.
        */

        obj1.requestService();
        obj2.requestService();
    }
}


/*
Choose the correct option to fill in place of CODE BLOCK so that the output is:

Room service is available for additional charge
Room service is included
*/