.class public final LA2/m;
.super Lt2/r;
.source "SourceFile"


# static fields
.field public static final d:LA2/m;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LA2/m;

    invoke-direct {v0}, Lt2/r;-><init>()V

    sput-object v0, LA2/m;->d:LA2/m;

    return-void
.end method


# virtual methods
.method public final k(Lb2/i;Ljava/lang/Runnable;)V
    .locals 2

    sget-object p1, LA2/e;->e:LA2/e;

    sget-object v0, LA2/l;->h:LA2/j;

    iget-object p1, p1, LA2/h;->d:LA2/c;

    const/4 v1, 0x0

    invoke-virtual {p1, p2, v0, v1}, LA2/c;->b(Ljava/lang/Runnable;LA2/j;Z)V

    return-void
.end method

.method public final l(Lb2/i;Ljava/lang/Runnable;)V
    .locals 2

    sget-object p1, LA2/e;->e:LA2/e;

    sget-object v0, LA2/l;->h:LA2/j;

    iget-object p1, p1, LA2/h;->d:LA2/c;

    const/4 v1, 0x1

    invoke-virtual {p1, p2, v0, v1}, LA2/c;->b(Ljava/lang/Runnable;LA2/j;Z)V

    return-void
.end method
