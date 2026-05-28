import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Player here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Player extends Actor
{
    int speed = 2;
    /**
     * Act - do whatever the Player wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    public void act()
    {
        moveAround();
        hitEnemy();
        winCondition();
    }
    
    public void moveAround()
    {
        if(Greenfoot.isKeyDown("r")){
            speed = speed + 2;
        }
        else{
            speed = 2;
        }

        if(Greenfoot.isKeyDown("right"))
        {
            turn(5);
        }
        if(Greenfoot.isKeyDown("left"))
        {
            turn(-5);
        }
        if(Greenfoot.isKeyDown("up"))
        {
            move(speed);
        }
        if(Greenfoot.isKeyDown("down"))
        {
            move(-5);
        }
        
    }
    
    public void hitEnemy()
    {
        if(isTouching(Enemy.class))
        {
            getWorld().addObject(new YouLose(),300, 200);
            getWorld().removeObject(this);
            
            Greenfoot.stop();
        }
    }
    
    public void winCondition()
    {
        if(getY() >= 399){
            getWorld().addObject(new YouWin(), 300, 200);
            Greenfoot.stop();
        }
    }
}
