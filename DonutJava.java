import java.util.Arrays;

public class DonutJava {
    public static void main(String[] args) throws Exception {
        double A = 0, B = 0, i, j;
        double[] z = new double[1760];
        char[] b = new char[1760];
        System.out.print("\033[2J");
        for (;;) {
            Arrays.fill(b, ' ');
            Arrays.fill(z, 0);
            for (j = 0; j < 6.28; j += 0.1) {
                for (i = 0; i < 6.28; i += 0.05) {
                    double c = Math.sin(i), d = Math.cos(j), e = Math.sin(A), f = Math.sin(j), g = Math.cos(A),
                           h = d + 2, D = 1 / (c * h * e + f * g + 5), l = Math.cos(i), m = Math.cos(B), n = Math.sin(B),
                           t = c * h * g - f * e;
                    // LARGURA REDUZIDA (30 centro, 20 escala)
                    int x = (int) (30 + 20 * D * (l * h * m - t * n));
                    int y = (int) (11 + 13 * D * (l * h * n + t * m));
                    int o = x + 80 * y;
                    int N = (int) (8 * ((f * e - c * d * g) * m - c * d * e - f * g - l * d * n));
                    if (22 > y && y > 0 && 80 > x && x > 0 && D > z[o]) {
                        z[o] = D;
                        b[o] = ".,-~:;=!*#$@".charAt(N > 0 ? N : 0);
                    }
                }
            }
            System.out.print("\033[H");
            StringBuilder s = new StringBuilder();
            for (int k = 0; k < 1760; k++) {
                s.append(b[k]).append(k % 80 == 79 ? "\n" : "");
            }
            System.out.print(s);
            A += 0.05;
            B += 0.03;
            Thread.sleep(30);
        }
    }
}
