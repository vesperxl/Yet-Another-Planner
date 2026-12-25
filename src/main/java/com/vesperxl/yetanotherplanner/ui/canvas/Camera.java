package com.vesperxl.yetanotherplanner.ui.canvas;

public class Camera {

    private float panX = 0;
    private float panY = 0;
    private float zoom = 1;
    private float targetZoom = 1;
    private float anchorX;
    private float anchorY;
    private float glideVelocityX;
    private float glideVelocityY;

    private static final int ZOOM_EASE_MS = 80;
    private static final float MIN_ZOOM = 0.05f;
    private static final float MAX_ZOOM = 3f;
    private static final double ZOOM_STEP = Math.pow(2, 0.2);
    private static final float GLIDE_EASE_MS = 100f;
    private static final float MIN_GLIDE_SPEED = 0.01f;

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
        float wanted = (float) (targetZoom * Math.pow(ZOOM_STEP, steps));
        targetZoom = Math.max(MIN_ZOOM, Math.min(MAX_ZOOM, wanted));
        anchorX = x;
        anchorY = y;

    }

    private void updateZoom(float elapsedMs) {
        if (zoom == targetZoom) return;

        float progress = 1 - (float) Math.exp(-elapsedMs / ZOOM_EASE_MS);
        float newZoom = zoom + (targetZoom - zoom) * progress;
        if (Math.abs(targetZoom - newZoom) < targetZoom * 0.001f) {
            newZoom = targetZoom;
        }
        applyZoom(newZoom);
    }

    private void applyZoom(float newZoom) {
        float ratio = newZoom / zoom;
        panX = anchorX - (anchorX - panX) * ratio;
        panY = anchorY - (anchorY - panY) * ratio;
        zoom = newZoom;
    }

    public void startGlide(float velocityX, float velocityY) {
        glideVelocityX = velocityX;
        glideVelocityY = velocityY;

    }

    public void stopGlide() {
        glideVelocityX = 0;
        glideVelocityY = 0;
    }

    private void updateGlide(float elapsedMs) {
        double velocity = Math.hypot(glideVelocityX, glideVelocityY);
        if (velocity < MIN_GLIDE_SPEED) return;

        panX = panX + glideVelocityX * elapsedMs;
        panY = panY + glideVelocityY * elapsedMs;

        double remaining = Math.exp(-elapsedMs / GLIDE_EASE_MS);
        glideVelocityX *= remaining;
        glideVelocityY *= remaining;

    }

    public void update(float elapsedMs) {
        updateGlide(elapsedMs);
        updateZoom(elapsedMs);
    }

}
