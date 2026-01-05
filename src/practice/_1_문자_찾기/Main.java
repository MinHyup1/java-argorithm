package src.practice._1_문자_찾기;

import java.util.Scanner;

public class Main {
    public int solution(String str, char t) {
        int answer = 0;
        String input2 = String.valueOf(t);
        for (int i = 0; i < str.length(); i++) {
            if(str.substring(i, i + 1).equalsIgnoreCase(input2)) {
                answer++;
            }
        }
        return answer;
    }

    public static void main(String[] args){
        Main T = new Main();
        Scanner kb = new Scanner(System.in);
        String str = kb.next();
        char c = kb.next().charAt(0);
        System.out.println(T.solution(str,c));
    }
}