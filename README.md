 ## w03_compose_coffee
![UI]( ./images/w03_compose_coffee.png)
- topBar와 bottomBar로 구성 (color = 0xFFFF7F00)
- bottomBar : Item 배치 (home, menu, settings)
- 사진 중앙 배치 

## w03_kakao_email
![UI]( ./images/w03_kakao_email.png)
- Spacer : 구분선 (투명한 박스)
- OutlinedTextField : 외곽선 박스
- Button : 버튼

## w04_keypad
![UI]( ./images/w04_keypad.png)
- 키패드 문자열 총 12개 (1~9, *, 0, #)  
- `LazyVerticalGrid` + `GridCells.Fixed(3)` 로 3열 고정 그리드 구현  
- 상단: 연락처 추가 / 중앙: 번호 표시 / 하단: 영상통화·통화·지우기 아이콘 

## w04_profile
![UI]( ./images/w04_profile.png)
- 상단에 프로필 사진과 이름, 설명을 표시.
- 하단은 2×2 격자(Grid) 형태로 취미, 좋아하는 음식, 음악, 게임 정보를 아이콘+텍스트로 배치.
- 각 셀은 얇은 회색 구분선으로 나뉨.

## w05_user_event
![UI]( ./images/w05_user_event.png)
- 카운터: 버튼으로 숫자를 증가시키거나 0으로 초기화.
- 스톱워치: 시작, 정지, 리셋 버튼으로 시간 측정.
- 색상 토글 버튼: 원형 버튼을 누를 때마다 빨강·파랑으로 전환.
