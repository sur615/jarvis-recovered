.class public final Landroidx/lifecycle/z;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Landroidx/lifecycle/D;


# direct methods
.method public constructor <init>(Landroidx/lifecycle/D;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/lifecycle/z;->b:Landroidx/lifecycle/D;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    iget-object v0, p0, Landroidx/lifecycle/z;->b:Landroidx/lifecycle/D;

    iget-object v0, v0, Landroidx/lifecycle/D;->mDataLock:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Landroidx/lifecycle/z;->b:Landroidx/lifecycle/D;

    iget-object v1, v1, Landroidx/lifecycle/D;->mPendingData:Ljava/lang/Object;

    iget-object v2, p0, Landroidx/lifecycle/z;->b:Landroidx/lifecycle/D;

    sget-object v3, Landroidx/lifecycle/D;->NOT_SET:Ljava/lang/Object;

    iput-object v3, v2, Landroidx/lifecycle/D;->mPendingData:Ljava/lang/Object;

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object v0, p0, Landroidx/lifecycle/z;->b:Landroidx/lifecycle/D;

    invoke-virtual {v0, v1}, Landroidx/lifecycle/D;->setValue(Ljava/lang/Object;)V

    return-void

    :catchall_0
    move-exception v1

    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v1
.end method
