export interface Course {
    courseId: number;
    courseCode: string;
    courseName: string;
    description: string;
    credits: number;
}

export interface SaveCourse {
    courseCode: string;
    courseName: string;
    description: string;
    credits: number;
}
