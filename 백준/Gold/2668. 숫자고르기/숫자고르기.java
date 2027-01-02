import java.io.*;
import java.util.*;

public class Main {
    static int n;
    static int[] arr;
    static boolean[] visited;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        n = Integer.parseInt(br.readLine());
        arr = new int[n + 1];

        for(int i = 1; i <= n; i++){
            arr[i] = Integer.parseInt(br.readLine());
        }
        Set<Integer> answer = new TreeSet<>();

        for(int i = 1; i <= n; i++){

            visited = new boolean[n + 1];

            Set<Integer> index = new HashSet<>();
            Set<Integer> value = new HashSet<>();

            int cur = i;

            // 이미 방문한 숫자가 나올 때까지 꼬리물기
            while(!visited[cur]){
                visited[cur] = true;

                index.add(cur);
                value.add(arr[cur]);

                cur = arr[cur];
            }

            if(index.equals(value)){
                answer.addAll(value);
            }
        }

        sb.append(answer.size()).append('\n');

        for(int num : answer){
            sb.append(num).append('\n');
        }

        System.out.print(sb);
    }
}