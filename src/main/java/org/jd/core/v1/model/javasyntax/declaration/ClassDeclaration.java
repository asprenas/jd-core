/*
 * Copyright (c) 2008, 2019 Emmanuel Dupuy.
 * This project is distributed under the GPLv3 license.
 * This is a Copyleft license that gives the user the right to use,
 * copy and modify the code freely for non-commercial purposes.
 */

package org.jd.core.v1.model.javasyntax.declaration;

import org.jd.core.v1.model.javasyntax.reference.BaseAnnotationReference;
import org.jd.core.v1.model.javasyntax.type.BaseType;
import org.jd.core.v1.model.javasyntax.type.BaseTypeParameter;
import org.jd.core.v1.model.javasyntax.type.ObjectType;

public class ClassDeclaration extends InterfaceDeclaration {
    protected ObjectType superType;
    private boolean valueClass;

    public boolean isValueClass() { return valueClass; }
    public void setValueClass(boolean valueClass) { this.valueClass = valueClass; }

    public ClassDeclaration(int flags, String internalName, String name, BodyDeclaration bodyDeclaration) {
        super(null, flags, internalName, name, null, null, bodyDeclaration);
    }

    public ClassDeclaration(BaseAnnotationReference annotationReferences, int flags, String internalName, String name, BaseTypeParameter typeParameters, ObjectType superType, BaseType interfaces, BodyDeclaration bodyDeclaration) {
        super(annotationReferences, flags, internalName, name, typeParameters, interfaces, bodyDeclaration);
        this.superType = superType;
    }

    public ObjectType getSuperType() {
        return superType;
    }

    // Java 16+ record: the record components (printed as the record header), null for a class
    protected BaseFormalParameter recordComponents;

    public BaseFormalParameter getRecordComponents() {
        return recordComponents;
    }

    public void setRecordComponents(BaseFormalParameter recordComponents) {
        this.recordComponents = recordComponents;
    }

    public boolean isRecord() {
        return recordComponents != null;
    }

    @Override
    public boolean isClassDeclaration() { return true; }

    @Override
    public void accept(DeclarationVisitor visitor) {
        visitor.visit(this);
    }

    @Override
    public String toString() {
        return "ClassDeclaration{" + internalTypeName + "}";
    }
}
