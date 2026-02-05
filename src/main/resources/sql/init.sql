CREATE DATABASE smart_ticket_agent;

CREATE TABLE ticket (
                        id                 BIGINT                                AUTO_INCREMENT PRIMARY KEY,
                        question           VARCHAR(255)                          NOT NULL comment '问题',
                        answer             TEXT                                  comment '答案',
                        status             VARCHAR(20) DEFAULT 'OPEN'            comment '状态',
                        creator            varchar(64) default ''                null comment '创建者',
                        create_time        datetime    default CURRENT_TIMESTAMP not null comment '创建时间',
                        updater            varchar(64) default ''                null comment '更新者',
                        update_time        datetime    default CURRENT_TIMESTAMP not null on update CURRENT_TIMESTAMP comment '更新时间',
                        deleted            bit         default b'0'              not null comment '是否删除'
)