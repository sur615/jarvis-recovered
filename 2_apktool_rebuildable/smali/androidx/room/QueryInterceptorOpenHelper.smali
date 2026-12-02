.class public final Landroidx/room/QueryInterceptorOpenHelper;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lo0/g;
.implements Landroidx/room/DelegatingOpenHelper;


# instance fields
.field private final delegate:Lo0/g;

.field private final queryCallback:Landroidx/room/RoomDatabase$QueryCallback;

.field private final queryCallbackExecutor:Ljava/util/concurrent/Executor;


# direct methods
.method public constructor <init>(Lo0/g;Ljava/util/concurrent/Executor;Landroidx/room/RoomDatabase$QueryCallback;)V
    .locals 1

    const-string v0, "delegate"

    invoke-static {v0, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "queryCallbackExecutor"

    invoke-static {v0, p2}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "queryCallback"

    invoke-static {v0, p3}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/room/QueryInterceptorOpenHelper;->delegate:Lo0/g;

    iput-object p2, p0, Landroidx/room/QueryInterceptorOpenHelper;->queryCallbackExecutor:Ljava/util/concurrent/Executor;

    iput-object p3, p0, Landroidx/room/QueryInterceptorOpenHelper;->queryCallback:Landroidx/room/RoomDatabase$QueryCallback;

    return-void
.end method


# virtual methods
.method public close()V
    .locals 1

    iget-object v0, p0, Landroidx/room/QueryInterceptorOpenHelper;->delegate:Lo0/g;

    invoke-interface {v0}, Ljava/io/Closeable;->close()V

    return-void
.end method

.method public getDatabaseName()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Landroidx/room/QueryInterceptorOpenHelper;->delegate:Lo0/g;

    invoke-interface {v0}, Lo0/g;->getDatabaseName()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public getDelegate()Lo0/g;
    .locals 1

    iget-object v0, p0, Landroidx/room/QueryInterceptorOpenHelper;->delegate:Lo0/g;

    return-object v0
.end method

.method public getReadableDatabase()Lo0/b;
    .locals 4

    new-instance v0, Landroidx/room/QueryInterceptorDatabase;

    invoke-virtual {p0}, Landroidx/room/QueryInterceptorOpenHelper;->getDelegate()Lo0/g;

    move-result-object v1

    invoke-interface {v1}, Lo0/g;->getReadableDatabase()Lo0/b;

    move-result-object v1

    iget-object v2, p0, Landroidx/room/QueryInterceptorOpenHelper;->queryCallbackExecutor:Ljava/util/concurrent/Executor;

    iget-object v3, p0, Landroidx/room/QueryInterceptorOpenHelper;->queryCallback:Landroidx/room/RoomDatabase$QueryCallback;

    invoke-direct {v0, v1, v2, v3}, Landroidx/room/QueryInterceptorDatabase;-><init>(Lo0/b;Ljava/util/concurrent/Executor;Landroidx/room/RoomDatabase$QueryCallback;)V

    return-object v0
.end method

.method public getWritableDatabase()Lo0/b;
    .locals 4

    new-instance v0, Landroidx/room/QueryInterceptorDatabase;

    invoke-virtual {p0}, Landroidx/room/QueryInterceptorOpenHelper;->getDelegate()Lo0/g;

    move-result-object v1

    invoke-interface {v1}, Lo0/g;->getWritableDatabase()Lo0/b;

    move-result-object v1

    iget-object v2, p0, Landroidx/room/QueryInterceptorOpenHelper;->queryCallbackExecutor:Ljava/util/concurrent/Executor;

    iget-object v3, p0, Landroidx/room/QueryInterceptorOpenHelper;->queryCallback:Landroidx/room/RoomDatabase$QueryCallback;

    invoke-direct {v0, v1, v2, v3}, Landroidx/room/QueryInterceptorDatabase;-><init>(Lo0/b;Ljava/util/concurrent/Executor;Landroidx/room/RoomDatabase$QueryCallback;)V

    return-object v0
.end method

.method public setWriteAheadLoggingEnabled(Z)V
    .locals 1

    iget-object v0, p0, Landroidx/room/QueryInterceptorOpenHelper;->delegate:Lo0/g;

    invoke-interface {v0, p1}, Lo0/g;->setWriteAheadLoggingEnabled(Z)V

    return-void
.end method
