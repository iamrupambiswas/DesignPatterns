public class Main {
    public static void main(String[] args) {
        YoutubeChannel channel = new YoutubeChannel();

        User user1 = new User("Alice");
        User user2 = new User("Bob");

        channel.subscribe(user1);
        channel.subscribe(user2);

        channel.uploadVideo("Design Patterns in Java");
    }
}
