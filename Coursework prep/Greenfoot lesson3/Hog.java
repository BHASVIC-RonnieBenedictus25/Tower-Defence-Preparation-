import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Hog here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Hog extends Actor
{
    int speed=1;
    int score=0;
    /**
     * Act - do whatever the Hog wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    public Hog()
    {
        getImage().scale(getImage().getWidth() / 3, getImage().getHeight() / 3);
    }
    
    public void act()
    {
        moveAround();
        hitFood();
        hitTeleporter();
        youLose();
        youWin();
    }
    
    public void moveAround()
    {
        if(Greenfoot.isKeyDown("right")){
            setLocation(getX() + speed, getY());
            if(hitWall())
            {
                setLocation(getX() - speed, getY());    
            }
        }
        if(Greenfoot.isKeyDown("left")){
            setLocation(getX() - speed, getY());
            if(hitWall())
            {
                setLocation(getX() + speed, getY());    
            }
        }
        if(Greenfoot.isKeyDown("up")){
            setLocation(getX(), getY() - speed);
            if(hitWall())
            {
                setLocation(getX(), getY() + speed);    
            }
        }
        if(Greenfoot.isKeyDown("down")){
            setLocation(getX(), getY() + speed);
            if(hitWall())
            {
                setLocation(getX(), getY() - speed);    
            }
        }
    }
    
    public boolean hitWall()
    {
        if(isTouching(Walls.class))
        {
            return true;
        }
        else{
            return false;
        }
    }
    
    public void hitFood()
    {
        if(getOneIntersectingObject(Cake.class) != null){
            getWorld().removeObject(getOneIntersectingObject(Cake.class));
            speed++;
            score++;
        }
    }

    public void hitTeleporter(){
        if(isTouching(Teleporter.class))
        {
            setLocation(29,514);
        }
    }
    
    public boolean hitEnemy()
    {
        if(isTouching(Enemy.class) || isTouching(Enemy2.class))
        {
            return true;
        }
        else{
            return false;
        }
    }
    
    public void youLose()
    {
        if (hitEnemy())
        {
            getWorld().addObject(new YouLose(), 275, 275);
            Greenfoot.stop();
        }
    }
    
    public void youWin()
    {
        if (isTouching(WinningPlatform.class) && score == 5)
        {
            getWorld().addObject(new YouWin(), 275, 275);
            Greenfoot.stop();
        }
    }
}
