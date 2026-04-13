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
        int numoftnt = 2000;
        float pitch = user.getPitch();
        double pitch_rad = Math.toRadians(pitch);

        for (int i = 0; i < numoftnt; i++) {
            TntEntity tnt = new TntEntity(world, user.getX(), user.getY() + 24, user.getZ(), user);
            tnt.setFuse(40);
            tnt.setOnFire(true);

            double yaw_rad = (2 * Math.PI / numoftnt) * i;  // evenly spaced radians
            double x = -Math.sin(yaw_rad) * Math.cos(pitch_rad);
            double z =  Math.cos(yaw_rad) * Math.cos(pitch_rad);

            tnt.setVelocity(x / 2, 0, z / 2);
            world.spawnEntity(tnt);
        }
        user.swingHand(hand);
        return ActionResult.SUCCESS;
    }
}