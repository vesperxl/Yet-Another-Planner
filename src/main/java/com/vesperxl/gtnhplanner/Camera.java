package com.vesperxl.gtnhplanner;

public class Camera {

    private float panX = 0;
    private float panY = 0;
    private float zoom = 1;

    private static final float MIN_ZOOM = 0.05f;
    private static final float MAX_ZOOM = 3f;
    private static final double ZOOM_STEP = Math.pow(2, 0.2);

    public float getPanX() {
        return panX;
    }

    public float getPanY() {
        return panY;
    }

    public float getZoom() {
        return zoom;
    }

    public void move(float dx, float dy) {
        panX += dx;
        panY += dy;
    }

    public void zoomAt(float x, float y, int steps) {
        float oldZoom = zoom;
        float wanted = (float) (oldZoom * Math.pow(ZOOM_STEP, steps));
        zoom = Math.max(MIN_ZOOM, Math.min(MAX_ZOOM, wanted));

        float ratio = zoom / oldZoom;
        panX = x - (x - panX) * ratio;
        panY = y - (y - panY) * ratio;
    }
}
