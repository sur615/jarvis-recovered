.class public abstract LB2/j;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:I

.field public static final b:LZ/p;

.field public static final c:LZ/p;

.field public static final d:LZ/p;

.field public static final e:LZ/p;

.field public static final f:I


# direct methods
.method static constructor <clinit>()V
    .locals 5

    const-string v0, "kotlinx.coroutines.semaphore.maxSpinCycles"

    const/16 v1, 0x64

    const/4 v2, 0x0

    const/16 v3, 0xc

    invoke-static {v0, v1, v2, v2, v3}, Ly2/a;->k(Ljava/lang/String;IIII)I

    move-result v0

    sput v0, LB2/j;->a:I

    new-instance v0, LZ/p;

    const-string v1, "PERMIT"

    const/4 v4, 0x4

    invoke-direct {v0, v1, v4}, LZ/p;-><init>(Ljava/lang/String;I)V

    sput-object v0, LB2/j;->b:LZ/p;

    new-instance v0, LZ/p;

    const-string v1, "TAKEN"

    invoke-direct {v0, v1, v4}, LZ/p;-><init>(Ljava/lang/String;I)V

    sput-object v0, LB2/j;->c:LZ/p;

    new-instance v0, LZ/p;

    const-string v1, "BROKEN"

    invoke-direct {v0, v1, v4}, LZ/p;-><init>(Ljava/lang/String;I)V

    sput-object v0, LB2/j;->d:LZ/p;

    new-instance v0, LZ/p;

    const-string v1, "CANCELLED"

    invoke-direct {v0, v1, v4}, LZ/p;-><init>(Ljava/lang/String;I)V

    sput-object v0, LB2/j;->e:LZ/p;

    const-string v0, "kotlinx.coroutines.semaphore.segmentSize"

    const/16 v1, 0x10

    invoke-static {v0, v1, v2, v2, v3}, Ly2/a;->k(Ljava/lang/String;IIII)I

    move-result v0

    sput v0, LB2/j;->f:I

    return-void
.end method
