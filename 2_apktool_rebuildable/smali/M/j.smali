.class public final LM/j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/ThreadFactory;


# virtual methods
.method public final newThread(Ljava/lang/Runnable;)Ljava/lang/Thread;
    .locals 1

    new-instance v0, LM/i;

    invoke-direct {v0, p1}, LM/i;-><init>(Ljava/lang/Runnable;)V

    return-object v0
.end method
