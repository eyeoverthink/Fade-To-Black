package entity.creatures;

public class Player {
}


/*
public class Player extends Creature {

    private Animation animationDown;
    private Animation animationUp;
    private Animation animationLeft;
    private Animation animationRight;
    private Animation animationStand;

    // melee variables
    private long lastAttackTimer;
    private long attackCoolDown = 800;
    private long attackTimer = attackCoolDown;

    // Inventory Variables
    private Inventory inventory;



// TODO All is working with chaarecter centered

    public Player(Handler handler, float x, float y) {

        // TODO My bounding box settings

        super(handler, x, y, Creature.DEFAULT_CREATURE_WIDTH, Creature.DEFAULT_CREATURE_HEIGHT);
        // TODO bounding box is the size of the body here
        bounds.x = 4;
        bounds.y = 38;
        bounds.width = 56;
        bounds.height = 28;

        // animations

        animationUp = new Animation(500, Assets.player_up);
        animationDown = new Animation(500, Assets.player_down);
        animationLeft = new Animation(500, Assets.player_left);
        animationRight = new Animation(500, Assets.player_right);
        animationStand = new Animation(500, Assets.player_still);

        inventory = new Inventory(handler);
    }


    @Override
    public void tick() {
        // animation section
        animationDown.tick();
        animationUp.tick();
        animationLeft.tick();
        animationRight.tick();
        // movement
        getInput();
        move();
        handler.getGameCamera().centerOnEntity(this);
        // attack input
        checkForAttack();

        // inventory section
        inventory.tick();


    }

    // todo : our attack input

    private void checkForAttack(){
        attackTimer += System.currentTimeMillis() - lastAttackTimer;
        lastAttackTimer = System.currentTimeMillis();

        // check to see if it cooled down before attacking again - if its under 800 milli-seconds wait

        if (attackTimer < attackCoolDown) {
            return;
        }

        if (inventory.isActive())
            return;

        Rectangle attackRectangle = new Rectangle();
        Rectangle collisionBounds = getCollisionBounds(0, 0);
        int attackRectangleSize = 20;
        attackRectangle.width = attackRectangleSize;
        attackRectangle.height = attackRectangleSize;

    if (handler.getKeyManager().attackUp) {
        attackRectangle.x = collisionBounds.x + collisionBounds.width / 2 - attackRectangleSize / 2;
        attackRectangle.y = collisionBounds.y - attackRectangleSize;
    } else if (handler.getKeyManager().attackDown) {
        attackRectangle.x = collisionBounds.x + collisionBounds.width / 2 - attackRectangleSize / 2;
        attackRectangle.y = collisionBounds.y + collisionBounds.height;
    } else if (handler.getKeyManager().attackLeft) {
        attackRectangle.x = collisionBounds.x - attackRectangleSize;
        attackRectangle.y = collisionBounds.y + collisionBounds.height / 2 -  attackRectangleSize / 2;
    } else if (handler.getKeyManager().attackRight) {
        attackRectangle.x = collisionBounds.x + collisionBounds.width;
        attackRectangle.y = collisionBounds.y + collisionBounds.height / 2 - attackRectangleSize / 2;
    } else {


        return;
    }
    System.out.println("attack time wait :" + attackTimer);
        attackTimer = 0;


    for(Entity e : handler.getWorld().getEntityManager().getEntities()){
        // making sure we don't hurt ourselves - checking for self
        if (e.equals(this))
            continue;
        // todo : here is where we decide how much power is taken away from melee attacking
        if (e.getCollisionBounds(0, 0).intersects(attackRectangle)) {
            e.hurt(5);
            return;
        }




    }


    }


    public void die(){
        System.out.println("You Died, Game Over..");
    }

    private void getInput(){
        xMove = 0;
        yMove = 0;
        if (inventory.isActive())
            return;

        if(handler.getKeyManager().up)
            yMove = -speed;
        if(handler.getKeyManager().down)
            yMove = speed;
        if(handler.getKeyManager().left)
            xMove = -speed;
        if(handler.getKeyManager().right)
            xMove = speed;
    }

    @Override
    public void render(Graphics g) {
         g.drawImage(getCurrentAnimationFrame(),(int) (x - handler.getGameCamera().getXOffset()),
               (int)(y - handler.getGameCamera().getYOffset()), width, height, null);
// todo : we must render our inventory

    }


    // OUR PRE RENDER FUNCTION FOR OUR MENU SCREEN

    public void postRender(Graphics g) {
        inventory.render(g);
    }


// todo : getters and setter for inventory
    public Inventory getInventory() {
        return inventory;
    }

    public void setInventory(Inventory inventory) {
        this.inventory = inventory;
    }

    // animation

    private BufferedImage getCurrentAnimationFrame(){
        if (xMove < 0){
            return animationLeft.getCurrentFrame();

        } else if (xMove > 0){
            return animationRight.getCurrentFrame();

        } else if (yMove < 0) {
            return animationUp.getCurrentFrame();

        } else if (yMove > 0) {
            return animationDown.getCurrentFrame();

        } else {
            return animationStand.getCurrentFrame();
        }

    }


}

 */