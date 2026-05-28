import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class MyWorld here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class MyWorld extends World
{
    int time = 0;
    /**
     * Constructor for objects of class MyWorld.
     */
    public MyWorld()
    {    
        // Create a new world with 550x550 cells with a cell size of 1x1 pixels.
        super(550, 550, 1); 
        prepare();

    }
    public void act()
    {
        time++;
        if(time % 120 == 0)
        {
            addObject(new Enemy(), Greenfoot.getRandomNumber(550), Greenfoot.getRandomNumber(550));
        }
    }

    /**
     * Prepare the world for the start of the program.
     * That is: create the initial objects and add them to the world.
     */
    private void prepare()
    {
        WallWidthLong wallWidthLong = new WallWidthLong();
        addObject(wallWidthLong, 82, 2);
        WallWidthLong wallWidthLong2 = new WallWidthLong();
        addObject(wallWidthLong2, 319, 2);
        WallWidthLong wallWidthLong3 = new WallWidthLong();
        addObject(wallWidthLong3, 95, 547);
        WallWidthLong wallWidthLong4 = new WallWidthLong();
        addObject(wallWidthLong4, 334, 547);
        WallWidthMedium wallWidthMedium = new WallWidthMedium();
        addObject(wallWidthMedium, 505, 3);
        WallWidthMedium wallWidthMedium2 = new WallWidthMedium();
        addObject(wallWidthMedium2, 503, 549);
        WallWidthMedium wallWidthMedium3 = new WallWidthMedium();
        addObject(wallWidthMedium3, 424, 164);
        WallWidthMedium wallWidthMedium4 = new WallWidthMedium();
        addObject(wallWidthMedium4, 486, 438);
        WallWidthMedium wallWidthMedium5 = new WallWidthMedium();
        addObject(wallWidthMedium5, 356, 113);
        WallWidthMedium wallWidthMedium6 = new WallWidthMedium();
        addObject(wallWidthMedium6, 41, 385);        
        WallWidthSmall wallWidthSmall = new WallWidthSmall();
        addObject(wallWidthSmall, 398, 381);
        WallWidthSmall wallWidthSmall2 = new WallWidthSmall();
        addObject(wallWidthSmall2, 246, 383);
        WallWidthSmall wallWidthSmall3 = new WallWidthSmall();
        addObject(wallWidthSmall3, 367, 381);
        WallWidthSmall wallWidthSmall4 = new WallWidthSmall();
        addObject(wallWidthSmall4, 521, 272);
        WallWidthSmall wallWidthSmall5 = new WallWidthSmall();
        addObject(wallWidthSmall5, 529, 114);
        WallWidthSmall wallWidthSmall6 = new WallWidthSmall();
        addObject(wallWidthSmall6, 418, 57);
        WallWidthSmall wallWidthSmall7 = new WallWidthSmall();
        addObject(wallWidthSmall7, 465, 54);
        WallWidthSmall wallWidthSmall8 = new WallWidthSmall();
        addObject(wallWidthSmall8, 238, 163);
        WallWidthSmall wallWidthSmall9 = new WallWidthSmall();
        addObject(wallWidthSmall9, 193, 164);
        WallWidthSmall wallWidthSmall10 = new WallWidthSmall();
        addObject(wallWidthSmall10, 191, 272);
        WallWidthSmall wallWidthSmall11 = new WallWidthSmall();
        addObject(wallWidthSmall11, 151, 272);
        WallWidthSmall wallWidthSmall12 = new WallWidthSmall();
        addObject(wallWidthSmall12, 246, 330);
        WallWidthSmall wallWidthSmall13 = new WallWidthSmall();
        addObject(wallWidthSmall13, 367, 328);
        WallWidthSmall wallWidthSmall14 = new WallWidthSmall();
        addObject(wallWidthSmall14, 407, 490);
        WallWidthSmall wallWidthSmall15 = new WallWidthSmall();
        addObject(wallWidthSmall15, 89, 494);
        WallWidthSmall wallWidthSmall16 = new WallWidthSmall();
        addObject(wallWidthSmall16, 148, 494);
        WallWidthSmall wallWidthSmall17 = new WallWidthSmall();
        addObject(wallWidthSmall17, 97, 220);
        WallWidthSmall wallWidthSmall18 = new WallWidthSmall();
        addObject(wallWidthSmall18, 128, 220);
        WallWidthSmall wallWidthSmall19 = new WallWidthSmall();
        addObject(wallWidthSmall19, 298, 490);
        WallWidthSmall wallWidthSmall20 = new WallWidthSmall();
        addObject(wallWidthSmall20, 28, 57);
        WallWidthSmall wallWidthSmall21 = new WallWidthSmall();
        addObject(wallWidthSmall21, 81, 168);
        WallWidthSmall wallWidthSmall22 = new WallWidthSmall();
        addObject(wallWidthSmall22, 188, 56);
        WallWidthSmall wallWidthSmall23 = new WallWidthSmall();
        addObject(wallWidthSmall23, 306, 271);
        WallWidthSmall wallWidthSmall24 = new WallWidthSmall();
        addObject(wallWidthSmall24, 366, 163);
        WallWidthSmall wallWidthSmall25 = new WallWidthSmall();
        addObject(wallWidthSmall25, 81, 328);
        WallWidthSmall wallWidthSmall26 = new WallWidthSmall();
        addObject(wallWidthSmall26, 83, 438);
        WallWidthSmall wallWidthSmall27 = new WallWidthSmall();
        addObject(wallWidthSmall27, 256, 217);
        WallWidthSmall wallWidthSmall28 = new WallWidthSmall();
        addObject(wallWidthSmall28, 137, 114);
        WallHeightLong wallHeightLong = new WallHeightLong();
        addObject(wallHeightLong,544,493);
        WallHeightLong wallHeightLong2 = new WallHeightLong();
        addObject(wallHeightLong2,545,358);
        wallHeightLong2.setLocation(544,379);
        WallHeightLong wallHeightLong3 = new WallHeightLong();
        addObject(wallHeightLong3,546,250);
        wallHeightLong3.setLocation(543,242);
        wallHeightLong3.setLocation(548,251);
        wallHeightLong3.setLocation(539,260);
        WallHeightLong wallHeightLong4 = new WallHeightLong();
        addObject(wallHeightLong4,540,146);
        wallHeightLong4.setLocation(544,111);
        wallHeightLong3.setLocation(544,208);
        WallHeightSmall wallHeightSmall = new WallHeightSmall();
        addObject(wallHeightSmall,544,296);
        WallHeightLong wallHeightLong5 = new WallHeightLong();
        addObject(wallHeightLong5,2,79);
        WallHeightLong wallHeightLong6 = new WallHeightLong();
        addObject(wallHeightLong6,1,206);
        WallHeightLong wallHeightLong7 = new WallHeightLong();
        addObject(wallHeightLong7,0,328);
        wallHeightLong5.setLocation(0,62);
        wallHeightLong5.setLocation(3,58);
        wallHeightLong6.setLocation(7,141);
        wallHeightLong5.setLocation(5,134);
        wallHeightLong7.setLocation(4,250);
        WallHeightLong wallHeightLong8 = new WallHeightLong();
        addObject(wallHeightLong8,1,377);
        wallHeightLong8.setLocation(1,365);
        WallHeightLong wallHeightLong9 = new WallHeightLong();
        addObject(wallHeightLong9,1,439);
        WallHeightSmall wallHeightSmall2 = new WallHeightSmall();
        addObject(wallHeightSmall2,323,82);
        wallHeightSmall2.setLocation(324,84);
        WallHeightSmall wallHeightSmall3 = new WallHeightSmall();
        addObject(wallHeightSmall3,380,28);
        WallHeightSmall wallHeightSmall4 = new WallHeightSmall();
        addObject(wallHeightSmall4,268,35);
        WallHeightSmall wallHeightSmall5 = new WallHeightSmall();
        addObject(wallHeightSmall5,159,31);
        WallHeightSmall wallHeightSmall6 = new WallHeightSmall();
        addObject(wallHeightSmall6,106,81);
        WallHeightSmall wallHeightSmall7 = new WallHeightSmall();
        addObject(wallHeightSmall7,217,90);
        wallHeightSmall7.setLocation(219,95);
        wallHeightSmall7.setLocation(217,83);
        wallHeightSmall6.setLocation(114,89);
        WallHeightSmall wallHeightSmall8 = new WallHeightSmall();
        addObject(wallHeightSmall8,164,139);
        WallHeightSmall wallHeightSmall9 = new WallHeightSmall();
        addObject(wallHeightSmall9,379,134);
        WallHeightSmall wallHeightSmall10 = new WallHeightSmall();
        addObject(wallHeightSmall10,430,190);
        WallHeightSmall wallHeightSmall11 = new WallHeightSmall();
        addObject(wallHeightSmall11,484,136);
        WallHeightSmall wallHeightSmall12 = new WallHeightSmall();
        addObject(wallHeightSmall12,381,461);
        WallHeightSmall wallHeightSmall13 = new WallHeightSmall();
        addObject(wallHeightSmall13,431,462);
        WallHeightSmall wallHeightSmall14 = new WallHeightSmall();
        addObject(wallHeightSmall14,492,518);
        WallHeightSmall wallHeightSmall15 = new WallHeightSmall();
        addObject(wallHeightSmall15,323,514);
        WallHeightSmall wallHeightSmall16 = new WallHeightSmall();
        addObject(wallHeightSmall16,267,412);
        WallHeightSmall wallHeightSmall17 = new WallHeightSmall();
        addObject(wallHeightSmall17,324,406);
        WallHeightSmall wallHeightSmall18 = new WallHeightSmall();
        addObject(wallHeightSmall18,163,406);
        WallHeightSmall wallHeightSmall19 = new WallHeightSmall();
        addObject(wallHeightSmall19,53,464);
        WallHeightSmall wallHeightSmall20 = new WallHeightSmall();
        addObject(wallHeightSmall20,161,301);
        WallHeightSmall wallHeightSmall21 = new WallHeightSmall();
        addObject(wallHeightSmall21,108,194);
        WallHeightMedium wallHeightMedium = new WallHeightMedium();
        addObject(wallHeightMedium,381,274);
        wallHeightMedium.setLocation(380,297);
        WallHeightMedium wallHeightMedium2 = new WallHeightMedium();
        addObject(wallHeightMedium2,436,342);
        WallHeightMedium wallHeightMedium3 = new WallHeightMedium();
        addObject(wallHeightMedium3,486,323);
        WallHeightMedium wallHeightMedium4 = new WallHeightMedium();
        addObject(wallHeightMedium4,327,219);
        WallHeightMedium wallHeightMedium5 = new WallHeightMedium();
        addObject(wallHeightMedium5,216,286);
        WallHeightMedium wallHeightMedium6 = new WallHeightMedium();
        addObject(wallHeightMedium6,53,276);
        WallHeightMedium wallHeightMedium7 = new WallHeightMedium();
        addObject(wallHeightMedium7,55,120);
        WallHeightMedium wallHeightMedium8 = new WallHeightMedium();
        addObject(wallHeightMedium8,271,174);
        wallHeightMedium7.setLocation(51,128);
        wallHeightMedium6.setLocation(55,297);
        WallHeightMedium wallHeightMedium9 = new WallHeightMedium();
        addObject(wallHeightMedium9,218,429);
        wallHeightMedium3.setLocation(483,319);
        WallWidthSmall wallWidthSmall29 = new WallWidthSmall();
        addObject(wallWidthSmall29,378,242);
        removeObject(wallWidthSmall29);
        WallHeightSmall wallHeightSmall22 = new WallHeightSmall();
        addObject(wallHeightSmall22,378,241);
        WallHeightSmall wallHeightSmall23 = new WallHeightSmall();
        addObject(wallHeightSmall23,485,368);
        WallHeightSmall wallHeightSmall24 = new WallHeightSmall();
        addObject(wallHeightSmall24,219,475);
        WallHeightSmall wallHeightSmall25 = new WallHeightSmall();
        addObject(wallHeightSmall25,54,240);
        WallHeightSmall wallHeightSmall26 = new WallHeightSmall();
        addObject(wallHeightSmall26,55,88);
        WallHeightSmall wallHeightSmall27 = new WallHeightSmall();
        addObject(wallHeightSmall27,268,129);
        WallHeightSmall wallHeightSmall28 = new WallHeightSmall();
        addObject(wallHeightSmall28,325,184);
        wallHeightMedium4.setLocation(326,239);
        WallHeightSmall wallHeightSmall29 = new WallHeightSmall();
        addObject(wallHeightSmall29,217,244);
        WallHeightSmall wallHeightSmall30 = new WallHeightSmall();
        addObject(wallHeightSmall30,434,302);
        WallWidthSmall wallWidthSmall30 = new WallWidthSmall();
        addObject(wallWidthSmall30,459,221);
        Hog hog = new Hog();
        addObject(hog,40,512);
        hog.setLocation(29,514);
        Cake cake = new Cake();
        addObject(cake,520,23);
        Cake cake2 = new Cake();
        addObject(cake2,36,14);
        Cake cake3 = new Cake();
        addObject(cake3,511,301);
        Cake cake4 = new Cake();
        addObject(cake4,346,131);
        Cake cake5 = new Cake();
        addObject(cake5,73,177);
        wallWidthSmall13.setLocation(378,329);
        wallWidthSmall13.setLocation(375,323);
        wallHeightMedium.setLocation(381,282);
        wallWidthSmall13.setLocation(423,318);
        wallWidthSmall13.setLocation(405,316);
        wallWidthSmall23.setLocation(327,273);
        wallWidthSmall27.setLocation(262,216);
        wallWidthSmall18.setLocation(141,216);
        wallWidthSmall27.setLocation(213,218);
        wallWidthSmall27.setLocation(236,217);
        wallWidthSmall18.setLocation(122,219);
        wallWidthSmall18.setLocation(134,229);
        removeObject(wallWidthSmall18);
        Teleporter teleporter = new Teleporter();
        addObject(teleporter,282,518);
        Teleporter teleporter2 = new Teleporter();
        addObject(teleporter2,342,35);
        Enemy enemy = new Enemy();
        addObject(enemy,Greenfoot.getRandomNumber(550),Greenfoot.getRandomNumber(550));
        Enemy enemy2 = new Enemy();
        addObject(enemy2,Greenfoot.getRandomNumber(550),Greenfoot.getRandomNumber(550));
        Enemy2 enemy22 = new Enemy2();
        addObject(enemy22,107,118);
        Enemy2 enemy23 = new Enemy2();
        addObject(enemy23,482,472);
        Enemy2 enemy24 = new Enemy2();
        addObject(enemy24,257,244);
        wallWidthSmall28.setLocation(171,195);
        wallWidthSmall28.setLocation(234,220);
        enemy22.setLocation(164,206);
        enemy23.setLocation(337,314);
        WinningPlatform winningPlatform = new WinningPlatform();
        addObject(winningPlatform,454,84);
    }
}