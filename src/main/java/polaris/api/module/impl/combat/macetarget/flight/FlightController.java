package polaris.api.module.impl.combat.macetarget.flight;

import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.MinecraftClient;
import polaris.api.module.impl.combat.aura.Angle;
import polaris.api.module.impl.combat.aura.MathAngle;
import polaris.api.module.impl.combat.macetarget.prediction.TargetPredictor;
import polaris.api.module.impl.combat.macetarget.state.MaceState;

public class FlightController {
    private static final MinecraftClient MC = MinecraftClient.getInstance();
    private final TargetPredictor predictor;
    private boolean predictionEnabled;
    private float height = 30.0f;

    public FlightController(TargetPredictor predictor) {
        this.predictor = predictor;
    }

    public void setPredictionEnabled(boolean predictionEnabled) {
        this.predictionEnabled = predictionEnabled;
    }

    public void setHeight(float height) {
        this.height = height;
    }

    public Vec3d getTargetPosition(LivingEntity target, MaceState.Stage stage) {
        if (target == null) {
            return Vec3d.ZERO;
        }
        if (this.predictionEnabled && this.predictor.isMoving()) {
            return this.predictor.getPredictedPosition(target, stage);
        }
        return target.getEyePos();
    }

    public Angle calculateAngle(LivingEntity target, MaceState.Stage stage) {
        if (target == null || FlightController.MC.player == null) {
            return MathAngle.cameraAngle();
        }
        Vec3d targetPos = this.getTargetPosition(target, stage);
        if (stage == MaceState.Stage.FLYING_UP) {
            return MathAngle.fromVec3d(targetPos.add(0.0, (double)this.height, 0.0).subtract(FlightController.MC.player.getEyePos()));
        }
        if (stage == MaceState.Stage.TARGETTING || stage == MaceState.Stage.ATTACKING) {
            return MathAngle.fromVec3d(targetPos.subtract(FlightController.MC.player.getEyePos()));
        }
        return MathAngle.cameraAngle();
    }
}

