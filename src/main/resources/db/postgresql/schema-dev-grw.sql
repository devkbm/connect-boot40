CREATE TABLE grwboard (
    created_dt        TIMESTAMP,
    created_user_id   VARCHAR(50),
    created_host_ip   VARCHAR(50),
    created_app_url   VARCHAR(500),
    modified_dt       TIMESTAMP,
    modified_user_id  VARCHAR(50),
    modified_host_ip  VARCHAR(50),
    modified_app_url  VARCHAR(500),
    board_id          BIGINT NOT NULL,
    board_p_id        BIGINT,
    board_type        VARCHAR(10) NOT NULL,
    board_name        VARCHAR(500),
    board_desc        TEXT,
    use_yn            BOOLEAN,
    seq               INT,
    category_yn       BOOLEAN,
    category          TEXT,
    CONSTRAINT pk_grwboard PRIMARY KEY (board_id)
);

COMMENT ON TABLE grwboard IS '게시판';


CREATE TABLE grwpost (
    created_dt        TIMESTAMP,
    created_user_id   VARCHAR(50),
    created_host_ip   VARCHAR(50),
    created_app_url   VARCHAR(500),
    modified_dt       TIMESTAMP,
    modified_user_id  VARCHAR(50),
    modified_host_ip  VARCHAR(50),
    modified_app_url  VARCHAR(500),
    post_id           BIGINT NOT NULL,
    post_p_id         BIGINT,
    board_id          BIGINT NOT NULL,
    user_id           VARCHAR(500) NOT NULL,
    title             VARCHAR(500),
    contents          TEXT,
    pwd               VARCHAR(500),
    depth_level       INT,
    hit_cnt           INT,
    top_fixed_yn      BOOLEAN,
    CONSTRAINT pk_grwpost PRIMARY KEY (post_id),
    CONSTRAINT fk_grwpost1
        FOREIGN KEY (board_id) REFERENCES grwboard (board_id)
);

COMMENT ON TABLE grwpost IS '게시글';


CREATE TABLE grwpostfile (
    created_dt        TIMESTAMP,
    created_user_id   VARCHAR(50),
    created_host_ip   VARCHAR(50),
    created_app_url   VARCHAR(500),
    modified_dt       TIMESTAMP,
    modified_user_id  VARCHAR(50),
    modified_host_ip  VARCHAR(50),
    modified_app_url  VARCHAR(500),
    post_file_id      BIGINT NOT NULL,
    post_id           BIGINT NOT NULL,
    file_id           BIGINT,
    file_path         VARCHAR(500),
    uuid              VARCHAR(500),
    file_nm           VARCHAR(500),
    file_size         BIGINT,
    content_type      VARCHAR(500),
    CONSTRAINT pk_grwpostfile PRIMARY KEY (post_file_id),
    CONSTRAINT fk_grwpostfile1
        FOREIGN KEY (post_id) REFERENCES grwpost (post_id)
);

COMMENT ON TABLE grwpostfile IS '게시글첨부파일';


CREATE TABLE grwpostcheck (
    created_dt        TIMESTAMP,
    created_user_id   VARCHAR(50),
    created_host_ip   VARCHAR(50),
    created_app_url   VARCHAR(500),
    modified_dt       TIMESTAMP,
    modified_user_id  VARCHAR(50),
    modified_host_ip  VARCHAR(50),
    modified_app_url  VARCHAR(500),
    post_id           BIGINT NOT NULL,
    user_id           VARCHAR(50) NOT NULL,
    hit_cnt           INT,
    CONSTRAINT pk_grwarticlecheck PRIMARY KEY (post_id, user_id),
    CONSTRAINT fk_grwarticlecheck1
        FOREIGN KEY (post_id) REFERENCES grwpost (post_id)
);

COMMENT ON TABLE grwpostcheck IS '게시글사용자조회수';


CREATE TABLE grwworkcalendar (
    created_dt        TIMESTAMP,
    created_user_id   VARCHAR(50),
    created_host_ip   VARCHAR(50),
    created_app_url   VARCHAR(500),
    modified_dt       TIMESTAMP,
    modified_user_id  VARCHAR(50),
    modified_host_ip  VARCHAR(50),
    modified_app_url  VARCHAR(500),
    id                BIGINT NOT NULL,
    calendar_name     VARCHAR(500) NOT NULL,
    color             VARCHAR(10),
    CONSTRAINT pk_grwworkcalendar PRIMARY KEY (id)
);

COMMENT ON TABLE grwworkcalendar IS 'WORKCALENDAR';


CREATE TABLE grwworkcalendarevent (
    created_dt        TIMESTAMP,
    created_user_id   VARCHAR(50),
    created_host_ip   VARCHAR(50),
    created_app_url   VARCHAR(500),
    modified_dt       TIMESTAMP,
    modified_user_id  VARCHAR(50),
    modified_host_ip  VARCHAR(50),
    modified_app_url  VARCHAR(500),
    id                BIGINT NOT NULL,
    fk_workcalendar   BIGINT NOT NULL,
    title             VARCHAR(500) NOT NULL,
    start_dt          TIMESTAMP,
    end_dt            TIMESTAMP,
    allday            BOOLEAN,
    CONSTRAINT pk_grwworkcalendarevent PRIMARY KEY (id),
    CONSTRAINT fk_grwworkcalendarevent1
        FOREIGN KEY (fk_workcalendar) REFERENCES grwworkcalendar (id)
);

COMMENT ON TABLE grwworkcalendarevent IS 'GRWWORKCALENDAREVENT';


CREATE TABLE grwworkcalendaruser (
    created_dt        TIMESTAMP,
    created_user_id   VARCHAR(50),
    created_host_ip   VARCHAR(50),
    created_app_url   VARCHAR(500),
    modified_dt       TIMESTAMP,
    modified_user_id  VARCHAR(50),
    modified_host_ip  VARCHAR(50),
    modified_app_url  VARCHAR(500),
    id                BIGINT NOT NULL,
    user_id           VARCHAR(500) NOT NULL,
    CONSTRAINT pk_grwworkcalendaruser PRIMARY KEY (id, user_id),
    CONSTRAINT fk_grwworkcalendaruser1
        FOREIGN KEY (id) REFERENCES grwworkcalendar (id)
);

COMMENT ON TABLE grwworkcalendaruser IS 'GRWWORKCALENDARUSER';


CREATE TABLE grwtodogroup (
    created_dt        TIMESTAMP,
    created_user_id   VARCHAR(50),
    created_host_ip   VARCHAR(50),
    created_app_url   VARCHAR(500),
    modified_dt       TIMESTAMP,
    modified_user_id  VARCHAR(50),
    modified_host_ip  VARCHAR(50),
    modified_app_url  VARCHAR(500),
    id                BIGINT NOT NULL,
    todo_group_name   VARCHAR(500) NOT NULL,
    user_id           VARCHAR(500) NOT NULL,
    CONSTRAINT pk_grwtodogroup PRIMARY KEY (id)
);

COMMENT ON TABLE grwtodogroup IS 'TODO그룹';


CREATE TABLE grwtodo (
    created_dt        TIMESTAMP,
    created_user_id   VARCHAR(50),
    created_host_ip   VARCHAR(50),
    created_app_url   VARCHAR(500),
    modified_dt       TIMESTAMP,
    modified_user_id  VARCHAR(50),
    modified_host_ip  VARCHAR(50),
    modified_app_url  VARCHAR(500),
    id                BIGINT NOT NULL,
    todo_group_id     BIGINT NOT NULL,
    todo              VARCHAR(500) NOT NULL,
    complete_yn       BOOLEAN,
    due_dt            TIMESTAMP,
    comments          VARCHAR(500),
    CONSTRAINT pk_grwtodo PRIMARY KEY (id),
    CONSTRAINT fk_grwtodo1
        FOREIGN KEY (todo_group_id) REFERENCES grwtodogroup (id)
);

COMMENT ON TABLE grwtodo IS 'TODO';


CREATE TABLE grwteam (
    created_dt        TIMESTAMP,
    created_user_id   VARCHAR(50),
    created_host_ip   VARCHAR(50),
    created_app_url   VARCHAR(500),
    modified_dt       TIMESTAMP,
    modified_user_id  VARCHAR(50),
    modified_host_ip  VARCHAR(50),
    modified_app_url  VARCHAR(500),
    team_id           BIGINT NOT NULL,
    team_name         VARCHAR(500) NOT NULL,
    CONSTRAINT pk_grwteam PRIMARY KEY (team_id)
);

COMMENT ON TABLE grwteam IS 'TEAM';


CREATE TABLE grwteamuser (
    created_dt        TIMESTAMP,
    created_user_id   VARCHAR(50),
    created_host_ip   VARCHAR(50),
    created_app_url   VARCHAR(500),
    modified_dt       TIMESTAMP,
    modified_user_id  VARCHAR(50),
    modified_host_ip  VARCHAR(50),
    modified_app_url  VARCHAR(500),
    team_id           BIGINT NOT NULL,
    user_id           VARCHAR(500) NOT NULL,
    authority         VARCHAR(500),
    CONSTRAINT pk_grwteamuser PRIMARY KEY (team_id, user_id),
    CONSTRAINT fk_grwteamuser1
        FOREIGN KEY (team_id) REFERENCES grwteam (team_id)
);

COMMENT ON TABLE grwteamuser IS 'TEAMUSER';