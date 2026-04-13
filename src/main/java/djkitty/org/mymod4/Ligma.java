package djkitty.org.mymod4;

import net.minecraft.entity.Entity;
import net.minecraft.entity.TntEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public class Ligma extends Item {
    public Ligma(Settings settings) {
        super(settings);
    }

    @Override

    public ActionResult use(World world, PlayerEntity user, Hand hand) {
        user.playSound(Mymod4.BOMB_SOUND, 3.0F, 1F);
        int numoftnt = 100;

        for (int i = 1; i <= numoftnt+1; i++) {

            TntEntity tnt = new TntEntity(
                world,
                user.getX(),
                user.getY()+24,
                user.getZ(),
                user
            );
            tnt.setFuse(40);

            tnt.setOnFire(true);
            float pitch = user.getPitch();  // -90 to 90°

            double thing = 360/numoftnt;

            double yaw_rad = thing*(i+1);
            double pitch_rad = Math.toRadians(pitch);

            double x = -Math.sin(yaw_rad) * Math.cos(pitch_rad);
            double z = Math.cos(yaw_rad) * Math.cos(pitch_rad);

            tnt.setVelocity(x/2, 0, z/2);

            world.spawnEntity(tnt);
        }
        user.swingHand(hand);
        return ActionResult.SUCCESS;
    }
}