-- 사용자
INSERT INTO users (id, name, login_id) VALUES (1, '홍길동', 'hong');
INSERT INTO users (id, name, login_id) VALUES (2, '김철수', 'kim');
INSERT INTO users (id, name, login_id) VALUES (3, '이영희', 'lee');

-- 사용자별 권한 (어떤 메뉴에 접근 가능한지)
-- 홍길동: 안전관리, 일반 메뉴만
INSERT INTO user_permission (id, user_id, menu_code) VALUES (1, 1, 'SAFETY');
INSERT INTO user_permission (id, user_id, menu_code) VALUES (2, 1, 'GENERAL');
-- 김철수: 설비점검, 구매조달, 일반 메뉴
INSERT INTO user_permission (id, user_id, menu_code) VALUES (3, 2, 'MAINTENANCE');
INSERT INTO user_permission (id, user_id, menu_code) VALUES (4, 2, 'PROCUREMENT');
INSERT INTO user_permission (id, user_id, menu_code) VALUES (5, 2, 'GENERAL');
-- 이영희: 전체 권한
INSERT INTO user_permission (id, user_id, menu_code) VALUES (6, 3, 'SAFETY');
INSERT INTO user_permission (id, user_id, menu_code) VALUES (7, 3, 'MAINTENANCE');
INSERT INTO user_permission (id, user_id, menu_code) VALUES (8, 3, 'PROCUREMENT');
INSERT INTO user_permission (id, user_id, menu_code) VALUES (9, 3, 'GENERAL');

-- 메뉴얼 (menu_code로 어느 메뉴 담당인지 구분)
INSERT INTO manual (id, title, content, menu_code, created_at) VALUES (1, '방사선 안전관리 지침', '방사선 구역 출입 및 안전 관리 절차에 관한 지침서입니다.', 'SAFETY', CURRENT_TIMESTAMP);
INSERT INTO manual (id, title, content, menu_code, created_at) VALUES (2, '비상 대피 안전 매뉴얼', '화재 및 비상상황 발생 시 대피 절차를 안내합니다.', 'SAFETY', CURRENT_TIMESTAMP);
INSERT INTO manual (id, title, content, menu_code, created_at) VALUES (3, '설비 정기점검 절차', '주요 설비의 정기점검 주기 및 체크리스트입니다.', 'MAINTENANCE', CURRENT_TIMESTAMP);
INSERT INTO manual (id, title, content, menu_code, created_at) VALUES (4, '전기설비 점검 체크리스트', '전기설비 안전점검 항목 및 이상 발생 시 조치 방법입니다.', 'MAINTENANCE', CURRENT_TIMESTAMP);
INSERT INTO manual (id, title, content, menu_code, created_at) VALUES (5, '자재 구매 요청 절차', '자재 구매 요청서 작성 및 승인 절차를 안내합니다.', 'PROCUREMENT', CURRENT_TIMESTAMP);
INSERT INTO manual (id, title, content, menu_code, created_at) VALUES (6, '사내 공통 업무 가이드', '사내 공통 업무 처리 기준 및 가이드라인입니다.', 'GENERAL', CURRENT_TIMESTAMP);
