### <font style="color:#404040;">项目介绍</font>

<font style="color:#404040;">云梦眠荐是项目旨在打造一个集 助眠（ASMR）音频播放、分享与管理 于一体的在线音频平台，为用户提供舒缓治愈的沉浸式听觉体验。系统支持 音频浏览、分类检索、收藏与稍后再听、播放记录与个性化推荐等功能，用户可在收听过程中 实时评论、点赞与分享，实现多维度互动体验。</font>

### <font style="color:#404040;">技术架构</font>

系统采用Java + Vue 技术栈，基于SpringBoot框架进行构建，采用前后端分离架构设计。

#### 前端技术选型

Vue3 + TypeScript + axios + Pinia + VueRouter + Element-Plus

```vue
1、下载依赖
pnpm install

2、启动项目
pnpm dev
```

#### 后端技术选型

JDK 17  + Spring Boot + MyBatis-plus + Mysql + Redis + RabbitMq + minio

> 下载依赖，前往application.yaml 配置好 Mysql ，Redis ，RabbitMq就完事了
>
> 对象存储服务采用动态配置机制去管理端更改下配置

### 运行环境及项目框架

| JDK 17                         |
| ------------------------------ |
| Mysql 8.0.30                   |
| SpringBoot 3.0.5               |
| Minio                          |
| MyBatis Plus 3.5.3.1           |
| RabbitMq 3.8                   |
| Maven 3.6.3                    |
| Nodejs ≥ 20.10.0  Npm ≥ 10.5.0 |
| Vue 3.x                        |
| Element - plus 2.11.3          |


### 项目功能

![](https://cdn.nlark.com/yuque/0/2025/png/51524607/1760944369127-3d88cd04-c51c-400d-b018-3b7444a03fed.png)

### 项目运行截图

![](https://cdn.nlark.com/yuque/0/2025/png/51524607/1760950197480-d98c555a-7201-4614-96c2-2e2ec6c3ece0.png)

首页推荐结果展示

![](https://cdn.nlark.com/yuque/0/2025/png/51524607/1760950234093-1f9fab6c-ad16-46b9-82a3-763419bc0f77.png)

首页全站作品分页展示

![](https://cdn.nlark.com/yuque/0/2025/png/51524607/1760950432484-68ebfdf9-6fb1-45ef-981c-94e1cacb7ac6.png)

作品详情页效果

![](https://cdn.nlark.com/yuque/0/2025/png/51524607/1760950466331-be0c6d0b-2092-4625-8c11-2e1a5de69a23.png)

评论区效果

![](https://cdn.nlark.com/yuque/0/2025/gif/51524607/1760951185003-ab382c70-25b6-425c-95e2-6124ed62fe82.gif)

个性化随机推荐效果演示



![](https://cdn.nlark.com/yuque/0/2025/png/51524607/1760950555500-e5dfc32f-a918-4595-b28c-cd12a61f67e1.png)

收藏夹效果演示

![](https://cdn.nlark.com/yuque/0/2025/png/51524607/1760950585578-25a14b81-d532-4c6f-ba70-f5355713027a.png)

收藏夹内容管理

![](https://cdn.nlark.com/yuque/0/2025/png/51524607/1760950606800-a7e36adb-96ee-41bb-9ecb-88c31907ee52.png)

作品元信息管理

![](https://cdn.nlark.com/yuque/0/2025/png/51524607/1760950648930-7e6e4f2c-5778-497c-8706-9c552dc360a3.png)

标签检索效果演示

![](https://cdn.nlark.com/yuque/0/2025/png/51524607/1760950809910-be32ea10-0a5c-4bfb-a2f2-34f91ea1450a.png)

pc播放器效果演示

![](https://cdn.nlark.com/yuque/0/2025/png/51524607/1760950831455-43865e94-5745-4c60-9575-e21bea55f977.png)

播放列表效果演示



![](https://cdn.nlark.com/yuque/0/2025/png/51524607/1760951286858-6d5876f7-c50e-481c-94dd-267da0c85805.png)![](https://cdn.nlark.com/yuque/0/2025/png/51524607/1760951302901-7316d3c1-b9bb-4f03-970d-404329951518.png)![](https://cdn.nlark.com/yuque/0/2025/png/51524607/1760951313656-7b7c0d3a-ca40-4177-9b52-cffdd7578f76.png)![](https://cdn.nlark.com/yuque/0/2025/png/51524607/1760951328502-aefb4e30-ab0a-4bc6-8416-83855f13eced.png)![](https://cdn.nlark.com/yuque/0/2025/png/51524607/1760951339351-39c6121e-e499-4a8d-9b2d-857571f72641.png)![](https://cdn.nlark.com/yuque/0/2025/png/51524607/1760951350857-a1ed1d32-3b84-4a06-bbba-8205095d0eba.png)![](https://cdn.nlark.com/yuque/0/2025/png/51524607/1760951365083-a1fb1399-12a5-415c-9eea-6bebaed7d7b1.png)![](https://cdn.nlark.com/yuque/0/2025/png/51524607/1760951374152-5fc56de8-1ae2-4333-806a-dacd5eaf95cf.png)![](https://cdn.nlark.com/yuque/0/2025/png/51524607/1760951387574-7ad718c2-d87e-42d6-a55a-44c6ef59d730.png)![](https://cdn.nlark.com/yuque/0/2025/png/51524607/1760951396909-60478a6f-e0aa-472a-8773-9aaee5f079cc.png)![](https://cdn.nlark.com/yuque/0/2025/png/51524607/1760951405158-25c2b7f8-161d-4f7a-aae6-431e6f0a1b06.png)![](https://cdn.nlark.com/yuque/0/2025/png/51524607/1760951413763-9ccc9a95-a0e2-4ff5-a61d-15482ce1b372.png)

移动端兼容演示

