void main() {
    User mujo = new User("Mujo", "Krkobabic", "mk@example.com");
    User haso = new User("Haso", "Samardzic", "hs@example.com");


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

    IO.println("---------------------------------------------------------------");

    Project projectX = new Project("FT", "X", "This is a description of project x", mujo);
    IO.println(projectX);

    IO.println("---------------------------------------------------------------");
    projectX.archive();
    IO.println(projectX.isArchived());

    projectX.restore();
    IO.println(projectX.isArchived());

    IO.println("---------------------------------------------------------------");
    Project projectY = new Project("IM", "Y", "This is a description of project y and it's different than x", haso);
    IO.println(projectY);
    IO.println("-------------------------Changing projectY--------------------------------------");
    projectY.setName("Definitely not Project Y :)");
    projectY.setDescription("This is a description for a changed project Y.");

    IO.println(projectY);

    IO.println("---------------------------------------------------------------");
    haso.setFirstName("Halid");
    haso.setLastName("Beslic");
    IO.println("---------------------------------------------------------------");
    IO.println(projectX);
    IO.println(projectY);
}
