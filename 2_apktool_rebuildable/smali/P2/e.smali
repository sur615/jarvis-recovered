.class public final LP2/e;
.super LF2/a;
.source "SourceFile"


# instance fields
.field public final synthetic e:I

.field public final synthetic f:LP2/f;


# direct methods
.method public constructor <init>(LP2/f;)V
    .locals 2

    const/4 v0, 0x0

    iput v0, p0, LP2/e;->e:I

    .line 2
    iput-object p1, p0, LP2/e;->f:LP2/f;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 3
    iget-object p1, p1, LP2/f;->l:Ljava/lang/String;

    .line 4
    const-string v1, " writer"

    .line 5
    invoke-static {v0, p1, v1}, LC1/a;->p(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const/4 v0, 0x1

    .line 6
    invoke-direct {p0, p1, v0}, LF2/a;-><init>(Ljava/lang/String;Z)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;LP2/f;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LP2/e;->e:I

    iput-object p2, p0, LP2/e;->f:LP2/f;

    const/4 p2, 0x1

    .line 1
    invoke-direct {p0, p1, p2}, LF2/a;-><init>(Ljava/lang/String;Z)V

    return-void
.end method


# virtual methods
.method public final a()J
    .locals 3

    iget v0, p0, LP2/e;->e:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LP2/e;->f:LP2/f;

    iget-object v0, v0, LP2/f;->g:LG2/j;

    invoke-static {v0}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    invoke-virtual {v0}, LG2/j;->d()V

    const-wide/16 v0, -0x1

    return-wide v0

    :pswitch_0
    iget-object v0, p0, LP2/e;->f:LP2/f;

    :try_start_0
    invoke-virtual {v0}, LP2/f;->h()Z

    move-result v0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    if-eqz v0, :cond_0

    const-wide/16 v0, 0x0

    goto :goto_0

    :catch_0
    move-exception v1

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, LP2/f;->c(Ljava/lang/Exception;LC2/w;)V

    :cond_0
    const-wide/16 v0, -0x1

    :goto_0
    return-wide v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
