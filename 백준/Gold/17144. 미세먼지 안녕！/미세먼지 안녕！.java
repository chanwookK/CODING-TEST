import java.util.*;
import java.lang.*;
import java.io.*;

// The main method must be in a class named "Main".
class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        StringTokenizer st = new StringTokenizer(br.readLine(), " ");
        int R, C, T;
        R = Integer.parseInt(st.nextToken());
        C = Integer.parseInt(st.nextToken());
        T = Integer.parseInt(st.nextToken());

        Room room = new Room(br, R, C);
        SimulationManager sm = new SimulationManager();

        bw.write(String.valueOf(sm.flow(T, room)));
        bw.flush();
        bw.close();
    }
}

class SimulationManager {
    public int flow(int endTime, Room room) {
        int time = 0;
        while (time != endTime) {
            room.diffusion();
            room.operateAirPurifier();
            //room.print(time);
            time++;
        }
        return room.calcAmountOfDust();
    }
}

class Room {
    int R;
    int C;
    int airPurifierCoord = -1;
    int[][] room;

    int[] dr = {1, -1, 0, 0};
    int[] dc = {0, 0, 1, -1};

    public void print(int time) {
        System.out.println("Time = " + time);
        for (int i = 0; i < R; i++) {
            for (int j = 0; j < C; j++) {
                System.out.print(room[i][j] + " ");
            }
            System.out.println();
        }
    }

    public int calcAmountOfDust() {
        int sum = 0;
        for (int i = 0; i < R; i++) {
            for (int j = 0; j < C; j++) {
                if (room[i][j] != -1) {
                    sum += room[i][j];
                }
            }
        }
        return sum;
    }

    public void diffusion() {
        int[][] buffer = new int[R][C];

        for (int i = 0; i < R; i++) {
            for (int j = 0; j < C; j++) {
                int diffusionAmount = room[i][j] / 5;
                int diffusionCount = 0;
                for (int k = 0; k < 4; k++) {
                    int nextR = i + dr[k];
                    int nextC = j + dc[k];
                    if (nextR >= R || nextC >= C|| nextR < 0 || nextC < 0) continue;
                    if (room[nextR][nextC] == -1) continue;
                    buffer[nextR][nextC] += diffusionAmount;
                    diffusionCount++;
                }
                room[i][j] -= diffusionAmount * diffusionCount;
            }
        }
        
        for (int i = 0; i < R; i++) {
            for (int j = 0; j < C; j++) {
                room[i][j] += buffer[i][j];
            }
        }
    }

    public void operateAirPurifier() {
        for (int i = airPurifierCoord; i > 0; i--) {
            if (room[i][0] == -1) room[i - 1][0] = 0;
            else {
                room[i][0] = room[i - 1][0];
            }
        }

        for (int i = 0; i < C - 1; i++) {
            room[0][i] = room[0][i + 1];
        }

        for (int i = 0; i < airPurifierCoord; i++) {
            room[i][C - 1] = room[i + 1][C - 1];
        }

        for (int i = C - 1; i > 1; i--) {
            room[airPurifierCoord][i] = room[airPurifierCoord][i - 1];
        }
        room[airPurifierCoord][1] = 0;

        for (int i = airPurifierCoord + 1; i < R - 1; i++) {
            if (room[i][0] == -1) room[i + 1][0] = 0;
            else {
                room[i][0] = room[i + 1][0];
            }
        }

        for (int i = 0; i < C - 1; i++) {
            room[R - 1][i] = room[R - 1][i + 1];
        }

        for (int i = R - 1; i > airPurifierCoord; i--) {
            room[i][C - 1] = room[i - 1][C - 1];
        }

        for (int i = C - 1; i > 1; i--) {
            room[airPurifierCoord + 1][i] = room[airPurifierCoord + 1][i - 1];
        }
        room[airPurifierCoord + 1][1] = 0;
    }
    
    public Room(BufferedReader br, int R, int C) throws Exception {
        this.R = R;
        this.C = C;
        room = new int[R][C];

        for (int i = 0; i < R; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine(), " ");
            for (int j = 0; j < C; j++) {
                room[i][j] = Integer.parseInt(st.nextToken());
                if (room[i][j] == -1 && airPurifierCoord == -1) {
                    airPurifierCoord = i;
                }
            }
        }
    }
}