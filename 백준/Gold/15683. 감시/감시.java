import java.util.*;
import java.lang.*;
import java.io.*;

// The main method must be in a class named "Main".
class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        StringTokenizer st = new StringTokenizer(br.readLine(), " ");
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        Room room = new Room(N, M, br);
        SimulationManager sm = new SimulationManager();
        sm.dfs(0, room);
        bw.write(String.valueOf(sm.minBlindSpotCount));
        bw.flush();
        bw.close();
    }
}

class SimulationManager {
    public int minBlindSpotCount = Integer.MAX_VALUE;
    
    public void dfs(int depth, Room room) {
        if (depth == room.cctvs.size()) {
            int blindSpotCount = room.blindSpotCount();
            if (minBlindSpotCount > blindSpotCount) {
                minBlindSpotCount = blindSpotCount;
                //room.print();
            }
            return;
        }

        CCTV cctv = room.cctvs.get(depth);
        for (int[] direction : cctv.direction) {
            Room newRoom = new Room(room);
            newRoom.roomCover(direction, cctv);
            dfs(depth + 1, newRoom);
        }
    }
}

class Room {
    int N;
    int M;
    int[][] room;
    public List<CCTV> cctvs = new ArrayList<>();

    public void print() {
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                System.out.print(room[i][j]);
            }
            System.out.println();
        }
    }
    public int blindSpotCount() {
        int count = 0;
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                if (room[i][j] == 0) count++;
            }
        }
        return count;
    }

    public void roomCover(int[] direction, CCTV cctv) {
        for (int i = 0; i < direction.length; i++) {
            if (i == 0 && direction[i] == 1) {
                for (int j = cctv.row - 1; j >= 0; j--) {
                    if (room[j][cctv.column] == 6) break;
                    room[j][cctv.column] = -1;
                }
            }
            
            if (i == 1 && direction[i] == 1) {
                for (int j = cctv.column + 1; j < M; j++) {
                    if (room[cctv.row][j] == 6) break;
                    room[cctv.row][j] = -1;
                }
            }

            if (i == 2 && direction[i] == 1) {
                for (int j = cctv.row + 1; j < N; j++) {
                    if (room[j][cctv.column] == 6) break;
                    room[j][cctv.column] = -1;
                }
            }
            
            if (i == 3 && direction[i] == 1) {
                for (int j = cctv.column - 1; j >= 0; j--) {
                    if (room[cctv.row][j] == 6) break;    
                    room[cctv.row][j] = -1;
                }
            }
        }
    }
    
    public Room(int N, int M, BufferedReader br) throws Exception {
        this.N = N;
        this.M = M;
        this.room = new int[N][M];
        
        for (int i = 0; i < N; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine(), " ");
            for (int j = 0; j < M; j++) {
                room[i][j] = Integer.parseInt(st.nextToken());
                if (room[i][j] > 0 && room[i][j] < 6) {
                    cctvs.add(new CCTV(room[i][j], i, j));
                }
            }
        }
    }

    public Room(Room copy) {
        this.N = copy.N;
        this.M = copy.M;
        this.cctvs = copy.cctvs;
        this.room = new int[N][M];
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                this.room[i][j] = copy.room[i][j];
            }
        }
    }
}

class CCTV {
    int type;
    int row;
    int column;
    public List<int[]> direction = new ArrayList<>();

    public CCTV(int type, int row, int column) {
        this.type = type;
        this.row = row;
        this.column = column;

        switch(type) {
            case 1: {
                int[] a = {1, 0, 0, 0};
                int[] b = {0, 1, 0, 0};
                int[] c = {0, 0, 1, 0};
                int[] d = {0, 0, 0, 1};
                direction.add(a);
                direction.add(b);
                direction.add(c);
                direction.add(d);
                break;
            }
            case 2: {
                int[] a = {1, 0, 1, 0};
                int[] b = {0, 1, 0, 1};
                direction.add(a);
                direction.add(b);
                break;
            }
            case 3: {
                int[] a = {1, 1, 0, 0};
                int[] b = {0, 1, 1, 0};
                int[] c = {0, 0, 1, 1};
                int[] d = {1, 0, 0, 1};
                direction.add(a);
                direction.add(b);
                direction.add(c);
                direction.add(d);
                break;
            }
            case 4: {
                int[] a = {1, 1, 1, 0};
                int[] b = {0, 1, 1, 1};
                int[] c = {1, 0, 1, 1};
                int[] d = {1, 1, 0, 1};
                direction.add(a);
                direction.add(b);
                direction.add(c);
                direction.add(d);
                break;
            }
            case 5: {
                int[] a = {1, 1, 1, 1};
                direction.add(a);
                break;
            }
        }
    }
}