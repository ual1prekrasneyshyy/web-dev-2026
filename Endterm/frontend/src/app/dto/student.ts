export interface Student {
    studentId: number;
    nickName: string;
    fullName: string;
    gpa: number;
    groupName: string;
    takenCourses: string[];
}

export interface ResponseContainer {
    content: Student[];
    pages: number;
    count: number;
}
