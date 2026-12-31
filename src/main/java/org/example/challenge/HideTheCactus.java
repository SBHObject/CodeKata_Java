package org.example.challenge;

import java.util.*;

//프로그래머스 코딩테스트
//https://school.programmers.co.kr/learn/courses/30/lessons/468379
public class HideTheCactus {
    public int[] solution(int m, int n, int h, int w, int[][] drops) {
        //기본값 0,0 설정
        int[] answer = {0,0};

        //드롭 위치를 가지는 배열
        int[][] dropField = new int[m][n];
        //모든 칸을 마지막 순서 +1 의 값으로 초기화
        for(int[] row : dropField) {
            Arrays.fill(row, drops.length + 1);
        }
        //드롭 위치 배열로 변환
        for(int order = 0; order < drops.length; order++){
             int fieldY = drops[order][0];
             int fieldX = drops[order][1];

             dropField[fieldY][fieldX] = order + 1;
        }

        int rowSlide = n - w + 1;
        int columnSlide = m - h + 1;

        //행 슬라이드
        int[][] rowMin = new int[m][rowSlide];

        //인덱스를 저장할 윈도우(덱)
        Deque<Integer> window = new ArrayDeque<>();

        //가로 슬라이딩
        for(int y = 0; y < m; y++) {
            for (int x = 0; x < n; x++) {
                //이번에 확인을 시작할 인덱스
                int left = x - w + 1;

                //인덱스 확인, 윈도우의 첫번째 인덱스가 left 보다 작으면 제거, 더이상 제거하지 않을때 까지 반복
                while (!window.isEmpty() && window.peekFirst() < left){
                    window.removeFirst();
                }

                //값 확인, 저장된 인덱스의 값이 현재 확인할 인덱스 보다 크면 제거, 더이상 제거하지 않을때 까지 반복
                while (!window.isEmpty() && dropField[y][window.peekLast()] >= dropField[y][x]){
                    window.removeLast();
                }

                //현재 확인한 인덱스 추가
                window.addLast(x);
                //정리된 배열에 값 저장
                if(left >= 0){
                    rowMin[y][left] = dropField[y][window.peekFirst()];
                }
            }

            //열을 넘어갈 때 윈도우 초기화;
            window.clear();
        }

        //열 슬라이드
        int[][]columnMin = new int[columnSlide][rowSlide];
        for(int x = 0; x < rowSlide; x++) {
            for (int y = 0; y < m; y++) {
                //이번에 확인할 인덱스
                int top = y - h + 1;

                //인덱스 확인, 윈도우의 첫번째 인덱스가 top 보다 작으면 제거, 더이상 제거하지 않을때 까지 반복
                while (!window.isEmpty() && window.peekFirst() < top){
                    window.removeFirst();
                }

                //값 확인, 저장된 인덱스의 값이 현재 확인할 인덱스 보다 크면 제거, 더이상 제거하지 않을때 까지 반복
                while (!window.isEmpty() && rowMin[window.peekLast()][x] >= rowMin[y][x]){
                    window.removeLast();
                }

                //마찬가지로 확인한 인덱스를 윈도우에 추가 후, 정리된 배열에 저장
                window.addLast(y);
                if(top >= 0){
                    columnMin[top][x] = rowMin[window.peekFirst()][x];
                }
            }

            //행을 넘어갈 때 윈도우 초기화
            window.clear();
        }

        //최대값의 좌표 획득 => columeMin가 슬라이딩이 완료된 배열, 이 배열에서 가장 큰 값이 있는 좌표를 반환
        int maxNum = 0;
        for(int y = 0; y < columnSlide; y++) {
            for (int x = 0; x < rowSlide; x++) {
                if (maxNum < columnMin[y][x]) {
                    maxNum = columnMin[y][x];
                    answer[0] = y;
                    answer[1] = x;
                }
            }
        }

        return answer;
    }
}
