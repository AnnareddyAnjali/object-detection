import cv2
from ultralytics import YOLO
# to import pretrained model clr

yolo = YOLO('yolov8s.pt')
#to select the cam 
vd = cv2.VideoCapture(0)
while True:
    #to read the frames 
    ret,frame=vd.read()
    results = yolo.track(frame, stream=True)
    for result in results:
        # get the classes names
        
        classes_names = result.names
        for box in result.boxes:
            [x1,y1,x2,y2]= box.xyxy[0]
            x1,y1,x2,y2 = int(x1),int(y1),int(x2),int(y2)
            #print(classes_names[int(box.cls[0])])
            colour='red'
            cv2.rectangle(frame, (x1, y1), (x2, y2), (0,255,0), 2)
            cv2.putText(frame, f'{classes_names[int(box.cls[0])]} {box.conf[0]:.2f}',
                        (x1, y1), cv2.FONT_HERSHEY_SIMPLEX, 1, (255,255,0), 2)
            cv2.imshow('frame', frame)
    if cv2.waitKey(1) & 0xFF == ord('q'):
        break
vd.release()
cv2.destroyAllWindows()