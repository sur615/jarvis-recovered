.class public final LA2/e;
.super LA2/h;
.source "SourceFile"


# static fields
.field public static final e:LA2/e;


# direct methods
.method static constructor <clinit>()V
    .locals 8

    new-instance v0, LA2/e;

    sget v2, LA2/l;->c:I

    sget v3, LA2/l;->d:I

    sget-wide v4, LA2/l;->e:J

    sget-object v6, LA2/l;->a:Ljava/lang/String;

    invoke-direct {v0}, Lt2/r;-><init>()V

    new-instance v7, LA2/c;

    move-object v1, v7

    invoke-direct/range {v1 .. v6}, LA2/c;-><init>(IIJLjava/lang/String;)V

    iput-object v7, v0, LA2/h;->d:LA2/c;

    sput-object v0, LA2/e;->e:LA2/e;

    return-void
.end method


# virtual methods
.method public final close()V
    .locals 2

    new-instance v0, Ljava/lang/UnsupportedOperationException;

    const-string v1, "Dispatchers.Default cannot be closed"

    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    const-string v0, "Dispatchers.Default"

    return-object v0
.end method
