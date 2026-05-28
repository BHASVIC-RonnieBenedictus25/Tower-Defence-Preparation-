import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class MyWorld here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class MyWorld extends World
{

    /**
     * Constructor for objects of class MyWorld.
     * 
     */
    public MyWorld()
    {    
        // Create a new world with 600x400 cells with a cell size of 1x1 pixels.
        super(600, 400, 1);
        prepare();
    }
    
    private void prepare()
    {
        Player player = new Player();
        addObject(player, 100, 200);
        Enemy fish1 = new Enemy();
        Enemy fish2 = new Enemy();
        Enemy fish3 = new Enemy();
        addObject(fish1, 300, 100);
        addObject(fish2, 300, 200);
        addObject(fish3, 300, 300);
        Enemy enemy4 = new Enemy();
        addObject(enemy4,476,171);
        Enemy enemy5 = new Enemy();
        addObject(enemy5,439,315);
        player.setLocation(154,-27);
        player.setLocation(167,21);
        fish1.setLocation(414,228);
    }
}
