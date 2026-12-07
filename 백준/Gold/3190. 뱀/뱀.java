import java.util.*;
import java.lang.*;
import java.io.*;

// The main method must be in a class named "Main".
class Main {
    public static int N;
    public static int K;
    public static int L;
    
    public static int[][] board;
    public static int[][] directionChange;

    public static int LEFT = -1;
    public static int RIGHT = 1;
    
    public static int TIME = 0;
    public static int DIRECTION = 1;

    public static int EMPTY = 0;
    public static int APPLE = 1;
    public static int SNAKE = 2;

    public static int[] dr = {-1, 0, 1, 0};
    public static int[] dc = {0, 1, 0, -1};
    
    
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        N = Integer.parseInt(br.readLine());
        board = new int[N][N];
        board[0][0] = SNAKE;
        
        K = Integer.parseInt(br.readLine());
        for (int i = 0; i < K; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine(), " ");
            board[Integer.parseInt(st.nextToken()) - 1][Integer.parseInt(st.nextToken()) - 1] = APPLE;
        }

        L = Integer.parseInt(br.readLine());
        directionChange = new int[L][2];
        for (int i = 0; i < L; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine(), " ");
            int time = Integer.parseInt(st.nextToken());
            String direction = st.nextToken();
            directionChange[i][TIME] = time;
            directionChange[i][DIRECTION] = direction.equals("D") ? RIGHT : LEFT;
        }        
        bw.write(String.valueOf(simulation()));
        bw.flush();
        bw.close();
    }

    public static int simulation() {
        Deque<int[]> tails = new ArrayDeque<>();
        int[] t = new int[2];
        t[0] = 0;
        t[1] = 0;
        tails.offer(t);
        
        int time = 0;
        int direction = 1;
        int curR = 0;
        int curC = 0;
        int nextDirectionChangeEventTime = directionChange[0][TIME];
        int nextDirectionChangeEventTimeIterator = 0;
        
        while (true) {
            time++;
            //뱀의 몸길이를 늘려 머리를 다음칸에 위치시킨다.
            int nextR = curR + dr[direction];
            int nextC = curC + dc[direction];

            if (nextR >= board.length || nextC >= board[0].length || nextR < 0 || nextC < 0) break;
            if (board[nextR][nextC] == SNAKE) break;
            
            
            t = new int[2];
            t[0] = nextR;
            t[1] = nextC;
            tails.offer(t);
            
            if (board[nextR][nextC] != APPLE) {
                int[] tail = tails.poll();
                board[tail[0]][tail[1]] = EMPTY;
            }
            board[nextR][nextC] = SNAKE;
            curR = nextR;
            curC = nextC;


            if (nextDirectionChangeEventTime == time) {
                direction += directionChange[nextDirectionChangeEventTimeIterator][DIRECTION];
                direction %= 4;
                if (direction < 0) direction = 3;
                
                nextDirectionChangeEventTimeIterator++;
                if (nextDirectionChangeEventTimeIterator == directionChange.length) {
                    nextDirectionChangeEventTime = -1;
                }
                else {
                    nextDirectionChangeEventTime = directionChange[nextDirectionChangeEventTimeIterator][TIME];
                }
            }
        }
        return time;
    }
}