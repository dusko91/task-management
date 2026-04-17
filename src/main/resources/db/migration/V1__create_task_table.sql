CREATE TABLE task
(
    id       BIGSERIAL                NOT NULL,
    name     VARCHAR(255)             NOT NULL,
    done     BOOLEAN                  NOT NULL,
    created  TIMESTAMP WITH TIME ZONE NOT NULL,
    priority VARCHAR(20)              NOT NULL,
    CONSTRAINT pk_task PRIMARY KEY (id)
);
