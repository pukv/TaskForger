void main() {
    User mujo = new User("Mujo", "Krkobabic", "mk@example.com");
    User haso = new User("Haso", "Stankovic", "hs@example.com");

    IO.println(mujo);
    IO.println(haso);

    mujo.deactivate();
    IO.println(mujo);

    mujo.activate();

    mujo.setFirstName("Marko");
    mujo.setLastName("Petrovic");
    mujo.setEmail("mp@example.com");

    mujo.setRole(UserRole.ADMIN);
    IO.println(mujo.isAdmin());
    IO.println(mujo);

    mujo.setRole(UserRole.VIEWER);
    IO.println(mujo.isAdmin());
    IO.println(mujo);
}
