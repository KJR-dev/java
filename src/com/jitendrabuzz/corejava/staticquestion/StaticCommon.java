package com.jitendrabuzz.corejava.staticquestion;

public class StaticCommon {
    public void staticDriver() {
        Account account = new Account();
        account.setAccountNumber(1234);
        account.setCustomerName("Jitendra Sahoo");
        account.setBalance(2000);
        Account.setRateOfInterest(10);
        System.out.println("Account number is " + account.getAccountNumber());
        System.out.println("Account customer name is " + account.getCustomerName());
        System.out.println("Account balance is " + account.getBalance());
        System.out.println("Account rate of interest is " + Account.rateOfInterest);
        System.out.println("Calculate rate of interest is " + account.calculateSimpleInterest(365));

        SuperCar superCar = SuperCar.getInstance();
        superCar.setOwnerName("Jitendra Sahoo");
        superCar.setBrand("BMW");
        superCar.setColour("Red");
        superCar.setPrice(1);
        System.out.println("Owner name is " + superCar.getOwnerName());
        System.out.println("Brand name is " + superCar.getBrand());
        System.out.println("Colour name is " + superCar.getColour());
        System.out.println("Price is " + superCar.getPrice());

        Video video = new Video();
        video.setVideoId(200);
        video.setTitle("hii");
        video.setLikes(50);
        video.setViews(50);
        System.out.println("Video id is " + video.getVideoId());
        System.out.println("Video title is " + video.getTitle());
        System.out.println("Video like is " + video.getLikes());
        System.out.println("Video view is " + video.getViews());
        System.out.println("Total video is " + Video.getTotalVideos());

        Batch batch = new Batch();
        batch.setCourseName("java");
        batch.setNoOfStudent(12);
        batch.setDays(30);
        batch.setTime(40);
        System.out.println("Batch code is " + Batch.getBatchCode());
        System.out.println("Batch no of batches is " + Batch.getNoOfBatches());
        System.out.println("Batch start date is " + Batch.getStartDate());
        System.out.println("Batch course name is " + batch.getCourseName());
        System.out.println("Batch no of student is " + batch.getNoOfStudent());
        System.out.println("Batch days " + batch.getDays());
        System.out.println("Batch times " + batch.getTime());

        Box box = new Box();
        box.setLength(12);
        box.setBreadth(12);
        box.setHeight(12);
        System.out.println("Length is " + box.getLength());
        System.out.println("Breadth is " + box.getBreadth());
        System.out.println("Height is " + box.getHeight());
        System.out.println("No of Box is " + Box.getCountBox());
    }
}
