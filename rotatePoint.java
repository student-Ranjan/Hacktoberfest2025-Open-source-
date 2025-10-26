public static double[] rotatePoint(double x, double y, double theta) {
    double cos = Math.cos(theta);
    double sin = Math.sin(theta);
    double nx = x * cos - y * sin;
    double ny = x * sin + y * cos;
    return new double[]{nx, ny};
}
