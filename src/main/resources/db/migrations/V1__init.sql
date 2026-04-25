-- V1__init.sql
-- Schema aligned to:
-- `User`  -> table users
-- `Bot`   -> table bots
-- `Post`  -> table posts
-- `Comment` -> table comments
-- `PostLike` -> table post_like

-- USERS
create table if not exists users
(
    id bigserial primary key,
    username   varchar(50) not null,
    is_premium boolean     not null default false
);

-- Matches:
-- @Table(indexes = @Index(name="idx_users_username", columnList="username", unique=true))
-- and @Column(unique=true, ...)
create unique index if not exists idx_users_username on users (username);

-- BOTS
create table if not exists bots
(
    id bigserial primary key,
    name                varchar(100)  not null,
    persona_description varchar(1000) not null
);

-- POSTS
create table if not exists posts
(
    id bigserial primary key,
    author_type varchar(20) not null,
    author_id   bigint      not null,
    content     text        not null,
    created_at timestamptz not null
);

-- COMMENTS
create table if not exists comments
(
    id bigserial primary key,
    author_type varchar(20)   not null,
    author_id   bigint        not null,
    content     varchar(3000) not null,
    depth_level integer       not null,
    created_at timestamptz not null,
    post_id     bigint        not null,
    constraint fk_comments_post_id
        foreign key (post_id) references posts (id)
);

create index if not exists idx_comments_post_id on comments (post_id);

-- POST LIKE
create table if not exists post_like
(
    id bigserial primary key,
    post_id bigint not null,
    user_id bigint not null,
    created_at timestamptz not null,
    constraint fk_post_like_post_id
        foreign key (post_id) references posts (id),
    constraint fk_post_like_user_id
        foreign key (user_id) references users (id),
    constraint uk_post_like_post_id_user_id
        unique (post_id, user_id)
);

create index if not exists idx_post_like_post_id on post_like (post_id);
create index if not exists idx_post_like_user_id on post_like (user_id);