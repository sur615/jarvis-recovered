.class public abstract La1/p;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final synthetic a:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "UTF-8"

    invoke-static {v0}, Ljava/nio/charset/Charset;->forName(Ljava/lang/String;)Ljava/nio/charset/Charset;

    return-void
.end method

.method public static a(Lm1/g0;)Lm1/k0;
    .locals 5

    invoke-static {}, Lm1/k0;->B()Lm1/h0;

    move-result-object v0

    invoke-virtual {p0}, Lm1/g0;->D()I

    move-result v1

    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/x;->e()V

    iget-object v2, v0, Lcom/google/crypto/tink/shaded/protobuf/x;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    check-cast v2, Lm1/k0;

    invoke-static {v2, v1}, Lm1/k0;->y(Lm1/k0;I)V

    invoke-virtual {p0}, Lm1/g0;->C()Ljava/util/List;

    move-result-object p0

    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lm1/f0;

    invoke-static {}, Lm1/j0;->D()Lm1/i0;

    move-result-object v2

    invoke-virtual {v1}, Lm1/f0;->C()Lm1/Y;

    move-result-object v3

    invoke-virtual {v3}, Lm1/Y;->D()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2}, Lcom/google/crypto/tink/shaded/protobuf/x;->e()V

    iget-object v4, v2, Lcom/google/crypto/tink/shaded/protobuf/x;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    check-cast v4, Lm1/j0;

    invoke-static {v4, v3}, Lm1/j0;->y(Lm1/j0;Ljava/lang/String;)V

    invoke-virtual {v1}, Lm1/f0;->F()Lm1/Z;

    move-result-object v3

    invoke-virtual {v2}, Lcom/google/crypto/tink/shaded/protobuf/x;->e()V

    iget-object v4, v2, Lcom/google/crypto/tink/shaded/protobuf/x;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    check-cast v4, Lm1/j0;

    invoke-static {v4, v3}, Lm1/j0;->A(Lm1/j0;Lm1/Z;)V

    invoke-virtual {v1}, Lm1/f0;->E()Lm1/r0;

    move-result-object v3

    invoke-virtual {v2}, Lcom/google/crypto/tink/shaded/protobuf/x;->e()V

    iget-object v4, v2, Lcom/google/crypto/tink/shaded/protobuf/x;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    check-cast v4, Lm1/j0;

    invoke-static {v4, v3}, Lm1/j0;->z(Lm1/j0;Lm1/r0;)V

    invoke-virtual {v1}, Lm1/f0;->D()I

    move-result v1

    invoke-virtual {v2}, Lcom/google/crypto/tink/shaded/protobuf/x;->e()V

    iget-object v3, v2, Lcom/google/crypto/tink/shaded/protobuf/x;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    check-cast v3, Lm1/j0;

    invoke-static {v3, v1}, Lm1/j0;->B(Lm1/j0;I)V

    invoke-virtual {v2}, Lcom/google/crypto/tink/shaded/protobuf/x;->b()Lcom/google/crypto/tink/shaded/protobuf/z;

    move-result-object v1

    check-cast v1, Lm1/j0;

    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/x;->e()V

    iget-object v2, v0, Lcom/google/crypto/tink/shaded/protobuf/x;->c:Lcom/google/crypto/tink/shaded/protobuf/z;

    check-cast v2, Lm1/k0;

    invoke-static {v2, v1}, Lm1/k0;->z(Lm1/k0;Lm1/j0;)V

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/x;->b()Lcom/google/crypto/tink/shaded/protobuf/z;

    move-result-object p0

    check-cast p0, Lm1/k0;

    return-object p0
.end method
