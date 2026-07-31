package polaris.api.drag.core;

public record ElementBounds(float x, float y, float width, float height) {
    public boolean contains(float pointX, float pointY) {
        return this.contains(pointX, pointY, 0.0f);
    }

    public boolean contains(float pointX, float pointY, float padding) {
        return pointX >= this.x - padding && pointX <= this.x + this.width + padding && pointY >= this.y - padding && pointY <= this.y + this.height + padding;
    }
}

