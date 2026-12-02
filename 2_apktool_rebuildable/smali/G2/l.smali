.class public final LG2/l;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/io/Closeable;


# instance fields
.field public final b:LQ2/r;

.field public final c:LQ2/q;

.field public final synthetic d:LG2/e;


# direct methods
.method public constructor <init>(LQ2/r;LQ2/q;LG2/e;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p3, p0, LG2/l;->d:LG2/e;

    const-string p3, "source"

    invoke-static {p3, p1}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string p3, "sink"

    invoke-static {p3, p2}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iput-object p1, p0, LG2/l;->b:LQ2/r;

    iput-object p2, p0, LG2/l;->c:LQ2/q;

    return-void
.end method


# virtual methods
.method public final close()V
    .locals 3

    const/4 v0, 0x0

    iget-object v1, p0, LG2/l;->d:LG2/e;

    const/4 v2, 0x1

    invoke-virtual {v1, v2, v2, v0}, LG2/e;->a(ZZLjava/io/IOException;)Ljava/io/IOException;

    return-void
.end method
