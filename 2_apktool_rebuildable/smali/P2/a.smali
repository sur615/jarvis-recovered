.class public final LP2/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/io/Closeable;


# instance fields
.field public final synthetic b:I

.field public final c:Z

.field public final d:LQ2/h;

.field public final e:Ljava/lang/Object;

.field public final f:Ljava/io/Closeable;


# direct methods
.method public constructor <init>(IZ)V
    .locals 2

    iput p1, p0, LP2/a;->b:I

    packed-switch p1, :pswitch_data_0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p2, p0, LP2/a;->c:Z

    new-instance p1, LQ2/h;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LP2/a;->d:LQ2/h;

    new-instance p2, Ljava/util/zip/Deflater;

    const/4 v0, -0x1

    const/4 v1, 0x1

    invoke-direct {p2, v0, v1}, Ljava/util/zip/Deflater;-><init>(IZ)V

    iput-object p2, p0, LP2/a;->e:Ljava/lang/Object;

    new-instance v0, LI2/f;

    invoke-direct {v0, p1, p2}, LI2/f;-><init>(LQ2/h;Ljava/util/zip/Deflater;)V

    iput-object v0, p0, LP2/a;->f:Ljava/io/Closeable;

    return-void

    :pswitch_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p2, p0, LP2/a;->c:Z

    new-instance p1, LQ2/h;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LP2/a;->d:LQ2/h;

    new-instance p2, Ljava/util/zip/Inflater;

    const/4 v0, 0x1

    invoke-direct {p2, v0}, Ljava/util/zip/Inflater;-><init>(Z)V

    iput-object p2, p0, LP2/a;->e:Ljava/lang/Object;

    new-instance v0, LQ2/n;

    new-instance v1, LQ2/r;

    invoke-direct {v1, p1}, LQ2/r;-><init>(LQ2/x;)V

    invoke-direct {v0, v1, p2}, LQ2/n;-><init>(LQ2/r;Ljava/util/zip/Inflater;)V

    iput-object v0, p0, LP2/a;->f:Ljava/io/Closeable;

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method public final close()V
    .locals 1

    iget v0, p0, LP2/a;->b:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LP2/a;->f:Ljava/io/Closeable;

    check-cast v0, LQ2/n;

    invoke-virtual {v0}, LQ2/n;->close()V

    return-void

    :pswitch_0
    iget-object v0, p0, LP2/a;->f:Ljava/io/Closeable;

    check-cast v0, LI2/f;

    invoke-virtual {v0}, LI2/f;->close()V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
